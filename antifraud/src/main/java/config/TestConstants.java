package config;

public final class TestConstants {
    private TestConstants() {}

    public static final Long ID_VALID = 1L;
    public static final Long ID_NOT_FOUND = 999L;

    public static final boolean BLOCKED_TRUE = true;
    public static final boolean BLOCKED_FALSE = false;
    public static final boolean SUSPICIOUS_TRUE = true;
    public static final boolean SUSPICIOUS_FALSE = false;

    public static final String REASON_BLOCKED = "Test Blocked Reason";
    public static final String REASON_SUSPICIOUS = "Test Suspicious Reason";

    public static final String ASPECT_TYPE_CARD = "Card";
    public static final String ASPECT_TYPE_PHONE = "Phone";
    public static final String ASPECT_TYPE_ACCOUNT = "Account";

    public static final String ASPECT_METHOD_CREATE_CARD = "createCard";
    public static final String ASPECT_METHOD_UPDATE_CARD = "updateCard";

    public static final String GET_CONTAINS_CARD_ID = "getCardById";

    public static final Long TEST_ID = 1L;
    public static final int EQUALS_EXTENDENT = 1;

    public static final String SUSPICIOUS_REASON = "Подозрительные действия";
    public static final String BLOCKED_REASON = "Причина блокировки";

    public static final String LOG_PART_BLOCKED_TRUE = ApplicationConstant.MSG_BLOCKED + "true";
    public static final String LOG_PART_SUSPICIOUS_TRUE = ApplicationConstant.MSG_SUSPICIOUS + "true";

}
