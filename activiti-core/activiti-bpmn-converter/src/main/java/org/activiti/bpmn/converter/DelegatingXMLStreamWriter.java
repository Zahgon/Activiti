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
package org.activiti.bpmn.converter;

import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;

/**
 */
abstract class DelegatingXMLStreamWriter implements XMLStreamWriter {

    private final XMLStreamWriter writer;

    public DelegatingXMLStreamWriter(XMLStreamWriter writer) {
        this.writer = writer;
    }

    public void writeStartElement(String localName) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStartElement(String namespaceURI, String localName) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStartElement(String prefix, String localName, String namespaceURI) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEmptyElement(String namespaceURI, String localName) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEmptyElement(String prefix, String localName, String namespaceURI) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEmptyElement(String localName) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEndElement() throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEndDocument() throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void close() throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void flush() throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeAttribute(String localName, String value) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeAttribute(String prefix, String namespaceURI, String localName, String value) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeAttribute(String namespaceURI, String localName, String value) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeNamespace(String prefix, String namespaceURI) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDefaultNamespace(String namespaceURI) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeComment(String data) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeProcessingInstruction(String target) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeProcessingInstruction(String target, String data) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeCData(String data) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeDTD(String dtd) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeEntityRef(String name) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStartDocument() throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStartDocument(String version) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeStartDocument(String encoding, String version) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeCharacters(String text) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void writeCharacters(char[] text, int start, int len) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPrefix(String uri) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrefix(String prefix, String uri) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultNamespace(String uri) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNamespaceContext(NamespaceContext context) throws XMLStreamException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public NamespaceContext getNamespaceContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object getProperty(String name) throws IllegalArgumentException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
