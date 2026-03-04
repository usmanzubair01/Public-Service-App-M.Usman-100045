package com.publicservice.app.models;

/**
 * Represents a single contact entry (hospital or hotel).
 */
public class ContactItem {

    private final String name;
    private final String phone;
    private final String subtitle;   // address for hospitals / category for hotels
    private final String rawPhone;   // digits-only for dialling

    public ContactItem(String name, String phone, String subtitle, String rawPhone) {
        this.name     = name;
        this.phone    = phone;
        this.subtitle = subtitle;
        this.rawPhone = rawPhone;
    }

    public String getName()     { return name;     }
    public String getPhone()    { return phone;     }
    public String getSubtitle() { return subtitle;  }
    public String getRawPhone() { return rawPhone;  }
}
