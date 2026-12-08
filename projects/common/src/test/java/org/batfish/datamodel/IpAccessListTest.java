package org.batfish.datamodel;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.google.common.collect.ImmutableList;
import org.batfish.common.util.BatfishObjectMapper;
import org.junit.jupiter.api.Test;

/** Tests of {@link IpAccessList}. */
class IpAccessListTest {
  @Test
  void testToBuilder() {
    IpAccessList acl =
        IpAccessList.builder()
            .setName("name")
            .setLines(ImmutableList.of(new AclAclLine("name", "aclName")))
            .setSourceName("sourceName")
            .setSourceType("sourceType")
            .setTraceMatchedLine(true)
            .build();
    assertEquals(acl, acl.toBuilder().build());
  }

  @Test
  void testJsonSerialization() {
    IpAccessList acl = IpAccessList.builder().setName("name").setTraceMatchedLine(true).build();
    assertEquals(acl, BatfishObjectMapper.clone(acl, IpAccessList.class));
  }
}
