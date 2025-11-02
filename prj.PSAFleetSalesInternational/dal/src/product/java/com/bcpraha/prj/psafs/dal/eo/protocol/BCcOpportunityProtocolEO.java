package com.bcpraha.prj.psafs.dal.eo.protocol;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcOpportunityProtocolEO}
 * </p>
 * <p>
 * Description: Opportunity protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.09.2022 10:55
 */
@Entity
@Table(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.SEQUENCE_NAME)
})
public class BCcOpportunityProtocolEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_OPPORTUNITY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_PROTOCOL_ID_NULLABLE, unique = true)
	private BCcDataId opportunityProtocolId;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.OPPORTUNITY_ID_NULLABLE)
	private BCcOpportunityEO opportunity;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_REQUEST_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.PROTOCOL_REQUEST_ID_NULLABLE)
	private BCcProtocolRequestEO protocolRequest;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_BY_NULLABLE)
	private BCcUserEO confirmedBy;

	@Nullable(BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_OPPORTUNITY_PROTOCOL_ENTITY.CONFIRMED_AT_NULLABLE)
	private Date confirmedAt;

	/**
	 * {@link BCcOpportunityProtocolEO}
	 */
	public BCcOpportunityProtocolEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getOpportunityProtocolId();
	}

	/**
	 * Gets opportunity.
	 *
	 * @return opportunity opportunity
	 */
	public BCcOpportunityEO getOpportunity() {
		return opportunity;
	}

	/**
	 * Sets opportunity.
	 *
	 * @param aOpportunity opportunity
	 */
	public void setOpportunity(BCcOpportunityEO aOpportunity) {
		opportunity = aOpportunity;
	}

	/**
	 * Gets opportunity protocol id.
	 *
	 * @return the opportunity protocol id
	 */
	public BCcDataId getOpportunityProtocolId() {
		return opportunityProtocolId;
	}

	/**
	 * Gets protocol.
	 *
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * Sets protocol.
	 *
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * Gets protocol request.
	 *
	 * @return the protocol request
	 */
	public BCcProtocolRequestEO getProtocolRequest() {
		return protocolRequest;
	}

	/**
	 * Sets protocol request.
	 *
	 * @param aProtocolRequest the protocol request
	 */
	public void setProtocolRequest(BCcProtocolRequestEO aProtocolRequest) {
		protocolRequest = aProtocolRequest;
	}

	/**
	 * Gets confirmed by.
	 *
	 * @return the confirmed by
	 */
	public BCcUserEO getConfirmedBy() {
		return confirmedBy;
	}

	/**
	 * Sets confirmed by.
	 *
	 * @param aConfirmedBy the confirmed by
	 */
	public void setConfirmedBy(BCcUserEO aConfirmedBy) {
		confirmedBy = aConfirmedBy;
	}

	/**
	 * Gets confirmed at.
	 *
	 * @return the confirmed at
	 */
	public Date getConfirmedAt() {
		return confirmedAt;
	}

	/**
	 * Sets confirmed at.
	 *
	 * @param aConfirmedAt the confirmed at
	 */
	public void setConfirmedAt(Date aConfirmedAt) {
		confirmedAt = aConfirmedAt;
	}
}
