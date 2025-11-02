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
 * Title: {@link BCcFpcOptLinkedExteriorColorEO}
 * </p>
 * <p>
 * Description: Fpc opt linked exterior color
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.01.2023 13:44
 */
@Entity
@Table(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.SEQUENCE_NAME)
})
public class BCcFpcOptLinkedExteriorColorEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.FPC_OPT_LINKED_EXTERIOR_COLOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.FPC_OPT_LINKED_EXTERIOR_COLOR_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.FPC_OPT_LINKED_EXTERIOR_COLOR_ID_NULLABLE, unique = true)
	private BCcDataId fpcOptLinkedExteriorColorId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.BMVSS_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.BMVSS_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.BMVSS_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.BMVSS_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.BMVSS_CODE_LENGTH)
	private String bmvsCode;

	@Nullable(BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.OPTIONAL_LINKED_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.OPTIONAL_LINKED_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.OPTIONAL_LINKED_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.OPTIONAL_LINKED_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.OPTIONAL_LINKED_CODE_LENGTH)
	private String optionalLinkedCode;

	@Nullable(BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.EXTERIOR_COLOR_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.EXTERIOR_COLOR_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.EXTERIOR_COLOR_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.EXTERIOR_COLOR_CODE_NULLABLE, length = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.EXTERIOR_COLOR_CODE_LENGTH)
	private String exteriorColorCode;

	@Nullable(BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.IS_DELETED_NULLABLE)
	private boolean deleted;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_FPC_OPT_LINKED_EXTERIOR_COLOR_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcFpcOptLinkedExteriorColorEO}
	 */
	public BCcFpcOptLinkedExteriorColorEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getFpcOptLinkedExteriorColorId();
	}

	/**
	 * Gets fpc opt linked exterior color id.
	 *
	 * @return the fpc opt linked exterior color id
	 */
	public BCcDataId getFpcOptLinkedExteriorColorId() {
		return fpcOptLinkedExteriorColorId;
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
	 * Gets optional liked code.
	 *
	 * @return the optional liked code
	 */
	public String getOptionalLinkedCode() {
		return optionalLinkedCode;
	}

	/**
	 * Sets optional liked code.
	 *
	 * @param aOptionalLikedCode the optional liked code
	 */
	public void setOptionalLinkedCode(String aOptionalLikedCode) {
		optionalLinkedCode = aOptionalLikedCode;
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
