package com.bcpraha.prj.hdsm.bl.common.system;

/**
 * <p>
 * Title: {@link BCsTestBenutzerHelper}
 * </p>
 * <p>
 * Description: Test user helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 4303 $
 * @date 6.2.2013 23:25:53
 */
public final class BCsTestBenutzerHelper {

    public static final BCiBenutzerTestParameter SYSTEM_ADMINISTRATOR = new BCcBenutzerTestParameter(
        3L,
        "supervisor",
        "hyundai2019",
        BCnBenutzerRolle.SYS_ADM,
        BCnMandant.HYUNDAI);

    public static final BCiBenutzerTestParameter INTERNAL_DEPARTMENTS_ADMIN = new BCcBenutzerTestParameter(
        3L,
        "supervisor",
        "hyundai2019",
        BCnBenutzerRolle.INTERNAL_DEPARTMENTS_ADMIN,
        BCnMandant.HYUNDAI);

    public static final BCiBenutzerTestParameter DEALER = new BCcBenutzerTestParameter(
        2L,
        "salesman",
        "hyundai2019",
        BCnBenutzerRolle.DEALER,
        BCnMandant.HYUNDAI);

    /**
     * Constructs {@link BCsTestBenutzerHelper}
     */
    private BCsTestBenutzerHelper() {
        super();
    }

}
