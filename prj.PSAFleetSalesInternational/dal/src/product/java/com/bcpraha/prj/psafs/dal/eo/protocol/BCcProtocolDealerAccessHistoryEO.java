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
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolDealerAccessHistoryEO}
 * </p>
 * <p>
 * Description: Protocol dealer access history
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2021 12:19
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolDealerAccessHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId protocolDealerAccessId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CAR_MODEL_HISTORY_ENTITY.PROTOCOL_CAR_MODEL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_HISTORY_ID_NULLABLE)
	private BCcProtocolHistoryEO protocolHistory;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.PROTOCOL_DEALER_ACCESS_ID_NULLABLE)
	private BCcProtocolDealerAccessEO protocolDealerAccess;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_HISTORY_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * {@link BCcProtocolDealerAccessHistoryEO}
	 */
	public BCcProtocolDealerAccessHistoryEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolDealerAccessId();
	}

	/**
	 * Gets protocol dealer access id.
	 *
	 * @return the protocol dealer access id
	 */
	public BCcDataId getProtocolDealerAccessId() {
		return protocolDealerAccessId;
	}

	/**
	 * Gets protocol history.
	 *
	 * @return the protocol history
	 */
	public BCcProtocolHistoryEO getProtocolHistory() {
		return protocolHistory;
	}

	/**
	 * Sets protocol history.
	 *
	 * @param aProtocolHistory the protocol history
	 */
	public void setProtocolHistory(BCcProtocolHistoryEO aProtocolHistory) {
		protocolHistory = aProtocolHistory;
	}

	/**
	 * Gets protocol dealer access.
	 *
	 * @return the protocol dealer access
	 */
	public BCcProtocolDealerAccessEO getProtocolDealerAccess() {
		return protocolDealerAccess;
	}

	/**
	 * Sets protocol dealer access.
	 *
	 * @param aProtocolDealerAccess the protocol dealer access
	 */
	public void setProtocolDealerAccess(BCcProtocolDealerAccessEO aProtocolDealerAccess) {
		protocolDealerAccess = aProtocolDealerAccess;
	}

	/**
	 * Gets dealer.
	 *
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer.
	 *
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * Is deleted boolean.
	 *
	 * @return the boolean
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * Sets deleted.
	 *
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}
}
