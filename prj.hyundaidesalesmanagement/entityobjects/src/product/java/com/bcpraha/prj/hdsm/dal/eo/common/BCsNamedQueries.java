package com.bcpraha.prj.hdsm.dal.eo.common;

import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCsNamedQueries}
 * </p>
 * <p>
 * Description: Class contains all Named Queries "names".
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/24/2019 10:33 AM
 */
public class BCsNamedQueries {

	private  BCsNamedQueries() {}

	private static final String NQ_PREFIX = "NamedQuery_";

	public static final String NQ_GET_HAENDLER_NUMMER_LIST_TO_IMPORT =
			NQ_PREFIX + BCcgDbMetadata.V_EXT_IMP_HAENDLER_ENTITY.ENTITY_NAME + "_GetHaendlerNummerToImport";

	public static final String NQ_GET_BESTELLUNG_NUMMER_LIST_TO_IMPORT =
			NQ_PREFIX + BCcgDbMetadata.V_EXT_IMP_BESTELLUNG_ENTITY.ENTITY_NAME + "_GetBestellungNummerListToImport";

	public static final String NQ_GET_MODELL_MATRIX_TO_IMPORT =
			NQ_PREFIX + BCcgDbMetadata.V_EXT_IMP_MODELL_MATRIX_ENTITY.ENTITY_NAME + "_GetModellMatrixToImport";

	public static final String NQ_GET_HAENDLER_MVZ_IMPORT =
			NQ_PREFIX + BCcgDbMetadata.V_EXT_IMP_HAENDLER_MVZ_ENTITY.ENTITY_NAME + "_GetHaendlerMvzToImport";

	public static final String NQ_GET_HAENDLER_VERTRAG_LIST =
			NQ_PREFIX + BCcgDbMetadata.V_EXT_IMP_HAENDLER_VERTRAG_ENTITY.ENTITY_NAME + "_GetHaendlerVertragList";
}
