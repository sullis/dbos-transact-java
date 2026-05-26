package dev.dbos.transact.conductor.protocol;

import java.util.ArrayList;
import java.util.List;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ValueDeserializer;

public class StringOrListDeserializer extends ValueDeserializer<List<String>> {
  @Override
  public List<String> deserialize(JsonParser p, DeserializationContext ctxt) {
    JsonNode node = p.objectReadContext().readTree(p);
    List<String> result = new ArrayList<>();
    if (node.isArray()) {
      for (JsonNode element : node) {
        result.add(element.asString());
      }
    } else if (node.isString()) {
      result.add(node.asString());
    }
    return result;
  }
}
