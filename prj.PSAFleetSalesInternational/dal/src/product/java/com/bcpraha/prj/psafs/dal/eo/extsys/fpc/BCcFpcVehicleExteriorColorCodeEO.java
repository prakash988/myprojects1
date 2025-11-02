package com.bcpraha.prj.psafs.dal.eo.extsys.fpc;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFpcVehicleExteriorColorCodeEO}
 * </p>
 * <p>
 * Description: Fpc vehicle exterior color code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:42
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcVehicleExteriorColorCodeEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.FPC_VEHICLE_EXTERIOR_COLOR_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.FPC_VEHICLE_EXTERIOR_COLOR_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.FPC_VEHICLE_EXTERIOR_COLOR_CODE_ID_NULLABLE, unique = true)
	private BCcDataId fpcVehicleExteriorColorCodeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.BMVSS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.BMVSS_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.BMVSS_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.BMVSS_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.BMVSS_CODE_LENGTH)
	private String bmvsCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_CODE_LENGTH)
	private String exteriorColorCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_DESCRIPTION_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_DESCRIPTION_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_DESCRIPTION_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.EXTERIOR_COLOR_DESCRIPTION_LENGTH)
	private String exteriorColorDescription;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.COLOR_TYPE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.COLOR_TYPE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.COLOR_TYPE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.COLOR_TYPE_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.COLOR_TYPE_CODE_LENGTH)
	private String colorTypeCode;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.CODE_CATEGORY_EXT_COLOR_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.CODE_CATEGORY_EXT_COLOR_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.CODE_CATEGORY_EXT_COLOR_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.CODE_CATEGORY_EXT_COLOR_NULLABLE, length = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.CODE_CATEGORY_EXT_COLOR_LENGTH)
	private String codeCategoryExtColor;

	@Nullable(BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_VEHICLE_EXTERIOR_COLOR_CODE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcVehicleExteriorColorCodeEO}
	 */
	public BCcFpcVehicleExteriorColorCodeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcVehicleExteriorColorCodeId();
	}

	/**
	 * Gets fpc vehicle exterior color code id.
	 *
	 * @return the fpc vehicle exterior color code id
	 */
	public BCcDataId getFpcVehicleExteriorColorCodeId() {
		return fpcVehicleExteriorColorCodeId;
	}

	@Override
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets bmvs code.
	 *
	 * @return the bmvs code
	 */
	public String getBmvsCode() {
		return bmvsCode;
	}

	/**
	 * Sets bmvs code.
	 *
	 * @param aBmvsCode the bmvs code
	 */
	public void setBmvsCode(String aBmvsCode) {
		bmvsCode = aBmvsCode;
	}

	/**
	 * Gets exterior color code.
	 *
	 * @return the exterior color code
	 */
	public String getExteriorColorCode() {
		return exteriorColorCode;
	}

	/**
	 * Sets exterior color code.
	 *
	 * @param aExteriorColorCode the exterior color code
	 */
	public void setExteriorColorCode(String aExteriorColorCode) {
		exteriorColorCode = aExteriorColorCode;
	}

	/**
	 * Gets exterior color description.
	 *
	 * @return the exterior color description
	 */
	public String getExteriorColorDescription() {
		return exteriorColorDescription;
	}

	/**
	 * Sets exterior color description.
	 *
	 * @param aExteriorColorDescription the exterior color description
	 */
	public void setExteriorColorDescription(String aExteriorColorDescription) {
		exteriorColorDescription = aExteriorColorDescription;
	}

	/**
	 * Gets color type code.
	 *
	 * @return the color type code
	 */
	public String getColorTypeCode() {
		return colorTypeCode;
	}

	/**
	 * Sets color type code.
	 *
	 * @param aColorTypeCode the color type code
	 */
	public void setColorTypeCode(String aColorTypeCode) {
		colorTypeCode = aColorTypeCode;
	}

	/**
	 * Gets code category ext color.
	 *
	 * @return the code category ext color
	 */
	public String getCodeCategoryExtColor() {
		return codeCategoryExtColor;
	}

	/**
	 * Sets code category ext color.
	 *
	 * @param aCodeCategoryExtColor the code category ext color
	 */
	public void setCodeCategoryExtColor(String aCodeCategoryExtColor) {
		codeCategoryExtColor = aCodeCategoryExtColor;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return deleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		deleted = aDeleted;
	}

	/**
	 * Gets last external system log.
	 *
	 * @return the last external system log
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * Sets last external system log.
	 *
	 * @param aLastExternalSystemLog the last external system log
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
