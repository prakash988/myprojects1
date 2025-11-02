package com.bcpraha.prj.psafs.bl.core.extsys.geos;

import java.util.Collections;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalDataType;

/**
 * <p>
 * Title: {@link BCnExternalGeosDataType}
 * </p>
 * <p>
 * Description: External GEOS data type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.10.2020 15:15
 */
public enum BCnExternalGeosDataType implements BCiExternalDataType {

	CAR_MODEL_VERSION("VERSION_EXTRACT", true, Collections.singleton("LV41")),
	CAR_MODEL_OPTION("OPTION_EXTRACT", true, Collections.singleton("LV04")),
	CAR_MODEL_OPTION_CATEGORY("CATEGORIE_EXTRACT", true, Collections.singleton("LV10")),
	CAR_MODEL_VERSION_OPTION("EQUIPEMENT_EXTRACT", true, Collections.singleton("LV16")),
	CAR_MODEL_VERSION_PAINT_TRIM("HABILLAGE_EXTRACT", true, Collections.singleton("LV19")),
	CAR_MODEL_VERSION_OPTION_PRICE("PRIX_ATTRIBUT_EXTRACT", true, Collections.singleton("LV28")),
	CAR_LINE("FAMILLE_EXTRACT", true, Collections.singleton("LV17")),
	CAR_BODY("SILHOUETTE_EXTRACT", true, Collections.singleton("LV40")),
	CAR_COUNTRY("BASE_EXTRACT", true, Collections.singleton("LV05")),
	CAR_CUSTOMER_SEGMENT("CLIENTELE_EXTRACT", true, Collections.singleton("LV11")),
	CAR_DESIGN("FINITION_EXTRACT", true, Collections.singleton("LV18")),
	CAR_ENGINE("MOTEUR_EXTRACT", true, Collections.singleton("LV22")),
	CAR_FUEL("ENERGIE_EXTRACT", true, Collections.singleton("LV15")),
	CAR_GEAR_BOX("BOITE_EXTRACT", true, Collections.singleton("LV06")),
	CAR_TAX("PF_EXTRACT", true, Collections.singleton("LV27")),
	CAR_UTILIZATION("VPVU_EXTRACT", true, Collections.singleton("LV42")),
	CAP_REFERENCE("CAP_CODE", true, Collections.singleton("GCAI")),
	OTHER("Other types", false, Collections.emptySet());

	private final String typeName;
	private final boolean supported;
	private final Set<String> supportedDataTypeCodeSet;

	BCnExternalGeosDataType(String aTypeName, boolean aSupported, Set<String> aSupportedDataTypeCodeSet) {
		typeName = aTypeName;
		supported = aSupported;
		supportedDataTypeCodeSet = aSupportedDataTypeCodeSet;
	}

	/**
	 * @return the typeName
	 */
	public String getTypeName() {
		return typeName;
	}

	/**
	 * @return the supportedDataTypeCodeSet
	 */
	public Set<String> getSupportedDataTypeCodeSet() {
		return supportedDataTypeCodeSet;
	}

	/**
	 * @return the supported
	 */
	@Override
	public boolean isSupported() {
		return supported;
	}

	/**
	 * Finds data type
	 *
	 * @param aExternalDataTypeCode code
	 * @return data type
	 */
	public static BCnExternalGeosDataType findDataType(String aExternalDataTypeCode) {
		String code = StringUtils.substring(aExternalDataTypeCode, 0, 4);
		for (BCnExternalGeosDataType dataType : BCnExternalGeosDataType.values()) {
			if (dataType.getSupportedDataTypeCodeSet().contains(code)) {
				return dataType;
			}
		}
		return BCnExternalGeosDataType.OTHER;
	}
}
