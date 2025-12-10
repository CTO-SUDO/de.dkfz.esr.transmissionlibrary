
package de.dkfz.esr.transmissionlibrary.utility;


import com.thoughtworks.xstream.converters.Converter;
import com.thoughtworks.xstream.converters.MarshallingContext;
import com.thoughtworks.xstream.converters.UnmarshallingContext;
import com.thoughtworks.xstream.io.HierarchicalStreamReader;
import com.thoughtworks.xstream.io.HierarchicalStreamWriter;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

/**
 * Converter for XStream.
 */
public class MapEntryConverter implements Converter {

  /* (non-Javadoc)
   * @see com.thoughtworks.xstream.converters.ConverterMatcher#canConvert(java.lang.Class)
   */
  @SuppressWarnings("rawtypes")
  @Override
  public boolean canConvert(Class clazz) {
    return AbstractMap.class.isAssignableFrom(clazz);
  }

  /* (non-Javadoc)
   * @see com.thoughtworks.xstream.converters.Converter#marshal(java.lang.Object, com.thoughtworks.xstream.io.HierarchicalStreamWriter, com.thoughtworks.xstream.converters.MarshallingContext)
   */
  @SuppressWarnings("unchecked")
  @Override
  public void marshal(Object value, HierarchicalStreamWriter writer, MarshallingContext context) {
    writer = marshal(value, writer);
  }

  private HierarchicalStreamWriter marshal(Object value, HierarchicalStreamWriter writer) {
    AbstractMap<String, Object> map = (AbstractMap<String, Object>) value;
    for (Entry<String, Object> entry : map.entrySet()) {
      writer.startNode(entry.getKey());
      if (entry.getValue() instanceof String) {
        writer.setValue((String) entry.getValue());
      } else {
        marshal(entry.getValue(), writer);
      }
      writer.endNode();
    }
    return writer;
  }

  /* (non-Javadoc)
   * @see com.thoughtworks.xstream.converters.Converter#unmarshal(com.thoughtworks.xstream.io.HierarchicalStreamReader, com.thoughtworks.xstream.converters.UnmarshallingContext)
   */
  @Override
  public Object unmarshal(HierarchicalStreamReader reader, UnmarshallingContext context) {
    Map<String, String> map = new HashMap<>();

    while (reader.hasMoreChildren()) {
      reader.moveDown();
      map.put(reader.getNodeName(), reader.getValue());
      reader.moveUp();
    }
    return map;
  }

}
