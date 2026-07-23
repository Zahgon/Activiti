/*
 * Copyright 2010-2026 Hyland Software, Inc. and its affiliates.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.activiti.image.impl;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Paint;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.Shape;
import java.awt.Stroke;
import java.awt.font.FontRenderContext;
import java.awt.font.LineBreakMeasurer;
import java.awt.font.TextAttribute;
import java.awt.font.TextLayout;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Line2D;
import java.awt.geom.Path2D;
import java.awt.geom.PathIterator;
import java.awt.geom.Rectangle2D;
import java.awt.geom.RoundRectangle2D;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.util.ArrayList;
import java.util.List;
import org.activiti.bpmn.model.AssociationDirection;
import org.activiti.bpmn.model.EventSubProcess;
import org.activiti.bpmn.model.GraphicInfo;
import org.activiti.bpmn.model.Transaction;
import org.activiti.image.exception.ActivitiImageException;
import org.activiti.image.impl.icon.BusinessRuleTaskIconType;
import org.activiti.image.impl.icon.CompensateIconType;
import org.activiti.image.impl.icon.CompensateThrowIconType;
import org.activiti.image.impl.icon.ErrorIconType;
import org.activiti.image.impl.icon.ErrorThrowIconType;
import org.activiti.image.impl.icon.IconType;
import org.activiti.image.impl.icon.LinkCatchIconType;
import org.activiti.image.impl.icon.LinkThrowIconType;
import org.activiti.image.impl.icon.ManualTaskIconType;
import org.activiti.image.impl.icon.MessageIconType;
import org.activiti.image.impl.icon.ReceiveTaskIconType;
import org.activiti.image.impl.icon.ScriptTaskIconType;
import org.activiti.image.impl.icon.SendTaskIconType;
import org.activiti.image.impl.icon.ServiceTaskIconType;
import org.activiti.image.impl.icon.SignalIconType;
import org.activiti.image.impl.icon.SignalThrowIconType;
import org.activiti.image.impl.icon.TaskIconType;
import org.activiti.image.impl.icon.TimerIconType;
import org.activiti.image.impl.icon.UserTaskIconType;
import org.apache.batik.dom.GenericDOMImplementation;
import org.apache.batik.svggen.SVGGraphics2DIOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;

/**
 * Represents a canvas on which BPMN 2.0 constructs can be drawn.
 * <p>
 * @see org.activiti.image.impl.DefaultProcessDiagramGenerator
 */
public class DefaultProcessDiagramCanvas {

    protected static final Logger LOGGER = LoggerFactory.getLogger(DefaultProcessDiagramCanvas.class);

    public enum SHAPE_TYPE {

        Rectangle, Rhombus, Ellipse
    }

    // Predefined sized
    protected static final int ARROW_WIDTH = 5;

    protected static final int CONDITIONAL_INDICATOR_WIDTH = 16;

    protected static final int DEFAULT_INDICATOR_WIDTH = 10;

    protected static final int MARKER_WIDTH = 12;

    protected static final int FONT_SIZE = 11;

    protected static final int FONT_SPACING = 2;

    protected static final int TEXT_PADDING = 3;

    protected static final int ANNOTATION_TEXT_PADDING = 7;

    protected static final int LINE_HEIGHT = FONT_SIZE + FONT_SPACING;

    // Colors
    protected static Color TASK_BOX_COLOR = new Color(249, 249, 249);

    protected static Color SUBPROCESS_BOX_COLOR = new Color(255, 255, 255);

    protected static Color EVENT_COLOR = new Color(255, 255, 255);

    protected static Color CONNECTION_COLOR = new Color(88, 88, 88);

    protected static Color CONDITIONAL_INDICATOR_COLOR = new Color(255, 255, 255);

    protected static Color HIGHLIGHT_CURRENT_COLOR = new Color(87, 255, 174);

    protected static Color HIGHLIGHT_COMPLETED_ACTIVITY_COLOR = new Color(51, 153, 255);

    protected static Color HIGHLIGHT_ERRORED_ACTIVITY_COLOR = new Color(255, 55, 87);

    protected static Color LABEL_COLOR = new Color(112, 146, 190);

    protected static Color TASK_BORDER_COLOR = new Color(187, 187, 187);

    protected static Color EVENT_BORDER_COLOR = new Color(88, 88, 88);

    protected static Color SUBPROCESS_BORDER_COLOR = new Color(0, 0, 0);

    // Fonts
    protected static Font LABEL_FONT = null;

    protected static Font ANNOTATION_FONT = null;

    // Strokes
    protected static Stroke THICK_TASK_BORDER_STROKE = new BasicStroke(4.0f);

    protected static Stroke GATEWAY_TYPE_STROKE = new BasicStroke(3.0f);

    protected static Stroke END_EVENT_STROKE = new BasicStroke(3.0f);

    protected static Stroke MULTI_INSTANCE_STROKE = new BasicStroke(1.3f);

    protected static Stroke EVENT_SUBPROCESS_STROKE = new BasicStroke(1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1.0f, new float[] { 1.0f }, 0.0f);

    protected static Stroke NON_INTERRUPTING_EVENT_STROKE = new BasicStroke(1.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1.0f, new float[] { 4.0f, 3.0f }, 0.0f);

    protected static Stroke HIGHLIGHT_FLOW_STROKE = new BasicStroke(2.0f);

    protected static Stroke ANNOTATION_STROKE = new BasicStroke(2.0f);

    protected static Stroke ASSOCIATION_STROKE = new BasicStroke(2.0f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 1.0f, new float[] { 2.0f, 2.0f }, 0.0f);

    // icons
    protected static int ICON_PADDING = 5;

    protected static TaskIconType USERTASK_IMAGE;

    protected static TaskIconType SCRIPTTASK_IMAGE;

    protected static TaskIconType SERVICETASK_IMAGE;

    protected static TaskIconType RECEIVETASK_IMAGE;

    protected static TaskIconType SENDTASK_IMAGE;

    protected static TaskIconType MANUALTASK_IMAGE;

    protected static TaskIconType BUSINESS_RULE_TASK_IMAGE;

    protected static IconType TIMER_IMAGE;

    protected static IconType COMPENSATE_THROW_IMAGE;

    protected static IconType COMPENSATE_CATCH_IMAGE;

    protected static IconType ERROR_THROW_IMAGE;

    protected static IconType ERROR_CATCH_IMAGE;

    protected static IconType MESSAGE_CATCH_IMAGE;

    protected static IconType SIGNAL_CATCH_IMAGE;

    protected static IconType SIGNAL_THROW_IMAGE;

    protected static IconType LINK_CATCH_IMAGE;

    protected static IconType LINK_THROW_IMAGE;

    protected int canvasWidth = -1;

    protected int canvasHeight = -1;

    protected int minX = -1;

    protected int minY = -1;

    protected ProcessDiagramSVGGraphics2D g;

    protected FontMetrics fontMetrics;

    protected boolean closed;

    protected String activityFontName = "Arial";

    protected String labelFontName = "Arial";

    protected String annotationFontName = "Arial";

    /**
     * Creates an empty canvas with given width and height.
     * <p>
     * Allows to specify minimal boundaries on the left and upper side of the
     * canvas. This is useful for diagrams that have white space there.
     * Everything beneath these minimum values will be cropped.
     * It's also possible to pass a specific font name and a class loader for the icon images.
     */
    public DefaultProcessDiagramCanvas(int width, int height, int minX, int minY, String activityFontName, String labelFontName, String annotationFontName) {
        this.canvasWidth = width;
        this.canvasHeight = height;
        this.minX = minX;
        this.minY = minY;
        if (activityFontName != null) {
            this.activityFontName = activityFontName;
        }
        if (labelFontName != null) {
            this.labelFontName = labelFontName;
        }
        if (annotationFontName != null) {
            this.annotationFontName = annotationFontName;
        }
        initialize();
    }

    /**
     * Creates an empty canvas with given width and height.
     * <p>
     * Allows to specify minimal boundaries on the left and upper side of the
     * canvas. This is useful for diagrams that have white space there (eg
     * Signavio). Everything beneath these minimum values will be cropped.
     * @param minX Hint that will be used when generating the image. Parts that fall
     * below minX on the horizontal scale will be cropped.
     * @param minY Hint that will be used when generating the image. Parts that fall
     * below minX on the horizontal scale will be cropped.
     */
    public DefaultProcessDiagramCanvas(int width, int height, int minX, int minY) {
        this.canvasWidth = width;
        this.canvasHeight = height;
        this.minX = minX;
        this.minY = minY;
        initialize();
    }

    public void initialize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public InputStream generateImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawNoneStartEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawTimerStartEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSignalStartEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawMessageStartEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawStartEvent(String id, String name, GraphicInfo graphicInfo, IconType icon) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawNoneEndEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawErrorEndEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawErrorStartEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingEvent(String id, GraphicInfo graphicInfo, boolean isInterrupting, IconType icon, String eventType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingCompensateEvent(String id, String name, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingCompensateEvent(String id, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingTimerEvent(String id, String name, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingTimerEvent(String id, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingErrorEvent(String id, String name, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingErrorEvent(String id, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingSignalEvent(String id, String name, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingSignalEvent(String id, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingMessageEvent(String id, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingMessageEvent(String id, String name, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCatchingLinkEvent(String id, String name, GraphicInfo graphicInfo, boolean isInterrupting) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawThrowingCompensateEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawThrowingSignalEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawThrowingLinkEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawThrowingNoneEvent(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSequenceflow(int srcX, int srcY, int targetX, int targetY, boolean conditional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSequenceflow(int srcX, int srcY, int targetX, int targetY, boolean conditional, boolean highLighted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawAssociation(int[] xPoints, int[] yPoints, AssociationDirection associationDirection, boolean highLighted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSequenceflow(int[] xPoints, int[] yPoints, boolean conditional, boolean isDefault, boolean highLighted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawConnection(int[] xPoints, int[] yPoints, boolean conditional, boolean isDefault, String connectionType, AssociationDirection associationDirection, boolean highLighted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSequenceflowWithoutArrow(int srcX, int srcY, int targetX, int targetY, boolean conditional) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSequenceflowWithoutArrow(int srcX, int srcY, int targetX, int targetY, boolean conditional, boolean highLighted) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawArrowHead(Line2D.Double line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawDefaultSequenceFlowIndicator(Line2D.Double line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawConditionalSequenceFlowIndicator(Line2D.Double line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawTask(TaskIconType icon, String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawPoolOrLane(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void drawTask(String id, String name, GraphicInfo graphicInfo, boolean thickBorder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void drawMultilineCentredText(String text, int x, int y, int boxWidth, int boxHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void drawMultilineAnnotationText(String text, int x, int y, int boxWidth, int boxHeight) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void drawMultilineText(String text, int x, int y, int boxWidth, int boxHeight, boolean centered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String fitTextToWidth(String original, int width) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawUserTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawScriptTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawServiceTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawReceiveTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawSendTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawManualTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawBusinessRuleTask(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawExpandedSubProcess(String id, String name, GraphicInfo graphicInfo, Class<?> type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCollapsedSubProcess(String id, String name, GraphicInfo graphicInfo, Boolean isTriggeredByEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCollapsedCallActivity(String id, String name, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void drawCollapsedTask(String id, String name, GraphicInfo graphicInfo, boolean thickBorder) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawCollapsedMarker(int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawActivityMarkers(int x, int y, int width, int height, boolean multiInstanceSequential, boolean multiInstanceParallel, boolean collapsed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawGateway(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawGatewayHighLight(GraphicInfo graphicInfo, Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawGatewayHighLightCompleted(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawGatewayHighLightErrored(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawParallelGateway(String id, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawExclusiveGateway(String id, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawInclusiveGateway(String id, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawEventBasedGateway(String id, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawMultiInstanceMarker(boolean sequential, int x, int y, int width, int height) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawHighLightCurrent(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawHighLightCompleted(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawHighLightErrored(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawHighLight(GraphicInfo graphicInfo, Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawEventHighLight(GraphicInfo graphicInfo, Color color) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawEventHighLightCompleted(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawEventHighLightErrored(GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawTextAnnotation(String id, String text, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawLabel(String text, GraphicInfo graphicInfo) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void drawLabel(String text, GraphicInfo graphicInfo, boolean centered) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GraphicInfo> connectionPerfectionizer(SHAPE_TYPE sourceShapeType, SHAPE_TYPE targetShapeType, GraphicInfo sourceGraphicInfo, GraphicInfo targetGraphicInfo, List<GraphicInfo> graphicInfoList) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method creates shape by type and coordinates.
     * @param shapeType
     * @param graphicInfo
     * @return Shape
     */
    private static Shape createShape(SHAPE_TYPE shapeType, GraphicInfo graphicInfo) {
        if (SHAPE_TYPE.Rectangle.equals(shapeType)) {
            // source is rectangle
            return new Rectangle2D.Double(graphicInfo.getX(), graphicInfo.getY(), graphicInfo.getWidth(), graphicInfo.getHeight());
        } else if (SHAPE_TYPE.Rhombus.equals(shapeType)) {
            // source is rhombus
            Path2D.Double rhombus = new Path2D.Double();
            rhombus.moveTo(graphicInfo.getX(), graphicInfo.getY() + graphicInfo.getHeight() / 2);
            rhombus.lineTo(graphicInfo.getX() + graphicInfo.getWidth() / 2, graphicInfo.getY() + graphicInfo.getHeight());
            rhombus.lineTo(graphicInfo.getX() + graphicInfo.getWidth(), graphicInfo.getY() + graphicInfo.getHeight() / 2);
            rhombus.lineTo(graphicInfo.getX() + graphicInfo.getWidth() / 2, graphicInfo.getY());
            rhombus.lineTo(graphicInfo.getX(), graphicInfo.getY() + graphicInfo.getHeight() / 2);
            rhombus.closePath();
            return rhombus;
        } else if (SHAPE_TYPE.Ellipse.equals(shapeType)) {
            // source is ellipse
            return new Ellipse2D.Double(graphicInfo.getX(), graphicInfo.getY(), graphicInfo.getWidth(), graphicInfo.getHeight());
        }
        // unknown source element, just do not correct coordinates
        return null;
    }

    /**
     * This method returns intersection point of shape border and line.
     * @param shape
     * @param line
     * @return Point
     */
    private static Point getIntersection(Shape shape, Line2D.Double line) {
        if (shape instanceof Ellipse2D) {
            return getEllipseIntersection(shape, line);
        } else if (shape instanceof Rectangle2D || shape instanceof Path2D) {
            return getShapeIntersection(shape, line);
        } else {
            // something strange
            return null;
        }
    }

    /**
     * This method calculates ellipse intersection with line
     * @param shape Bounds of this shape used to calculate parameters of inscribed into this bounds ellipse.
     * @param line
     * @return Intersection point
     */
    private static Point getEllipseIntersection(Shape shape, Line2D.Double line) {
        double angle = Math.atan2(line.y2 - line.y1, line.x2 - line.x1);
        double x = (shape.getBounds2D().getWidth() / 2) * Math.cos(angle) + shape.getBounds2D().getCenterX();
        double y = (shape.getBounds2D().getHeight() / 2) * Math.sin(angle) + shape.getBounds2D().getCenterY();
        Point p = new Point();
        p.setLocation(x, y);
        return p;
    }

    /**
     * This method calculates shape intersection with line.
     * @param shape
     * @param line
     * @return Intersection point
     */
    private static Point getShapeIntersection(Shape shape, Line2D.Double line) {
        PathIterator it = shape.getPathIterator(null);
        double[] coords = new double[6];
        double[] pos = new double[2];
        Line2D.Double l = new Line2D.Double();
        while (!it.isDone()) {
            int type = it.currentSegment(coords);
            switch(type) {
                case PathIterator.SEG_MOVETO:
                    pos[0] = coords[0];
                    pos[1] = coords[1];
                    break;
                case PathIterator.SEG_LINETO:
                    l = new Line2D.Double(pos[0], pos[1], coords[0], coords[1]);
                    if (line.intersectsLine(l)) {
                        return getLinesIntersection(line, l);
                    }
                    pos[0] = coords[0];
                    pos[1] = coords[1];
                    break;
                case PathIterator.SEG_CLOSE:
                    break;
                default:
            }
            it.next();
        }
        return null;
    }

    /**
     * This method calculates intersections of two lines.
     * @param a Line 1
     * @param b Line 2
     * @return Intersection point
     */
    private static Point getLinesIntersection(Line2D a, Line2D b) {
        double d = (a.getX1() - a.getX2()) * (b.getY2() - b.getY1()) - (a.getY1() - a.getY2()) * (b.getX2() - b.getX1());
        double da = (a.getX1() - b.getX1()) * (b.getY2() - b.getY1()) - (a.getY1() - b.getY1()) * (b.getX2() - b.getX1());
        double ta = da / d;
        Point p = new Point();
        p.setLocation(a.getX1() + ta * (a.getX2() - a.getX1()), a.getY1() + ta * (a.getY2() - a.getY1()));
        return p;
    }
}
