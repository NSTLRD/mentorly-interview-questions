package com.mentorly.interview.midlevel;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.Map;

import com.mentorly.interview.midlevel.model.AccountKey;
import com.mentorly.interview.midlevel.model.MutableAccountKey;
import org.junit.jupiter.api.Test;

class Q1HashMapKeyTest {

    private final Map<MutableAccountKey, String> owners = new HashMap<>();
    private final MutableAccountKey key = new MutableAccountKey("ACC-1");

    @Test
    void aChangedKeyLosesItsValue() {
        owners.put(key, "Ana");
        key.setNumber("ACC-2");

        assertThat(owners.get(key)).isNull();
        assertThat(owners.get(new MutableAccountKey("ACC-1"))).isNull();
        assertThat(owners.get(new MutableAccountKey("ACC-2"))).isNull();
    }

    @Test
    void theValueIsStillInsideTheMap() {
        owners.put(key, "Ana");
        key.setNumber("ACC-2");

        assertThat(owners).hasSize(1);
        assertThat(owners.values()).containsExactly("Ana");
    }

    @Test
    void aRecordFindsItsValueWithAnotherEqualInstance() {
        Map<AccountKey, String> safeOwners = new HashMap<>();
        safeOwners.put(new AccountKey("ACC-1"), "Ana");

        assertThat(safeOwners.get(new AccountKey("ACC-1"))).isEqualTo("Ana");
    }
}
