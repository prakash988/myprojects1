package com.bcpraha.prj.psafs.dal.eo.extsys.arcad;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcArcadZoneEO}
 * </p>
 * <p>
 * Description: Arcad zone EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 12:51
 */
@Entity
@Table(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.SEQUENCE_NAME)
})
public class BCcArcadZoneEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ARCAD_ZONE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ARCAD_ZONE_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ARCAD_ZONE_ID_NULLABLE, unique = true)
	private BCcDataId arcadZoneId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_CODE_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_CODE_LENGTH)
	private String zoneCode;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.REGION_CODE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.REGION_CODE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.REGION_CODE_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.REGION_CODE_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.REGION_CODE_LENGTH)
	private String regionCode;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.BUSINESS_TYPE_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.BUSINESS_TYPE_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.BUSINESS_TYPE_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.BUSINESS_TYPE_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.BUSINESS_TYPE_LENGTH)
	private String businessType;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_NAME_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_NAME_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_NAME_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_NAME_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.ZONE_NAME_LENGTH)
	private String zoneName;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LINKED_RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LINKED_RRDI_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LINKED_RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LINKED_RRDI_NUMBER_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LINKED_RRDI_NUMBER_LENGTH)
	private String linkedRrdiNumber;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.RESPONSIBLE_USER_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.RESPONSIBLE_USER_IDENT_LENGTH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.RESPONSIBLE_USER_IDENT_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.RESPONSIBLE_USER_IDENT_NULLABLE, length = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.RESPONSIBLE_USER_IDENT_LENGTH)
	private String responsibleUserIdent;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.ESY_ARCAD_ZONE_ENTITY.LAST_EXTERNAL_SYSTEM_LOG_ID_NULLABLE)
	private BCcExternalSystemLogEO lastExternalSystemLog;

	/**
	 * {@link BCcArcadZoneEO}
	 */
	public BCcArcadZoneEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getArcadZoneId();
	}

	/**
	 * @return the arcadZoneId
	 */
	public BCcDataId getArcadZoneId() {
		return arcadZoneId;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the zoneCode
	 */
	public String getZoneCode() {
		return zoneCode;
	}

	/**
	 * @param aZoneCode the zoneCode
	 */
	public void setZoneCode(String aZoneCode) {
		zoneCode = aZoneCode;
	}

	/**
	 * @return the regionCode
	 */
	public String getRegionCode() {
		return regionCode;
	}

	/**
	 * @param aRegionCode the regionCode
	 */
	public void setRegionCode(String aRegionCode) {
		regionCode = aRegionCode;
	}

	/**
	 * @return the businessType
	 */
	public String getBusinessType() {
		return businessType;
	}

	/**
	 * @param aBusinessType the businessType
	 */
	public void setBusinessType(String aBusinessType) {
		businessType = aBusinessType;
	}

	/**
	 * @return the zoneName
	 */
	public String getZoneName() {
		return zoneName;
	}

	/**
	 * @param aZoneName the zoneName
	 */
	public void setZoneName(String aZoneName) {
		zoneName = aZoneName;
	}

	/**
	 * @return the linkedRrdiNumber
	 */
	public String getLinkedRrdiNumber() {
		return linkedRrdiNumber;
	}

	/**
	 * @param aLinkedRrdiNumber the linkedRrdiNumber
	 */
	public void setLinkedRrdiNumber(String aLinkedRrdiNumber) {
		linkedRrdiNumber = aLinkedRrdiNumber;
	}

	/**
	 * @return the responsibleUserIdent
	 */
	public String getResponsibleUserIdent() {
		return responsibleUserIdent;
	}

	/**
	 * @param aResponsibleUserIdent the responsibleUserIdent
	 */
	public void setResponsibleUserIdent(String aResponsibleUserIdent) {
		responsibleUserIdent = aResponsibleUserIdent;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the changedAtAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAtAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the validUntilAt
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntilAt the validUntilAt
	 */
	public void setValidUntil(Date aValidUntilAt) {
		validUntil = aValidUntilAt;
	}

	/**
	 * @return the lastExternalSystemLog
	 */
	public BCcExternalSystemLogEO getLastExternalSystemLog() {
		return lastExternalSystemLog;
	}

	/**
	 * @param aLastExternalSystemLog the lastExternalSystemLog
	 */
	public void setLastExternalSystemLog(BCcExternalSystemLogEO aLastExternalSystemLog) {
		lastExternalSystemLog = aLastExternalSystemLog;
	}
}
