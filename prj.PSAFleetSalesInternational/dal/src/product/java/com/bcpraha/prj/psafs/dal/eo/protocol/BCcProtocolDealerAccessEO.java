package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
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
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolDealerAccessEO}
 * </p>
 * <p>
 * Description: Protocol dealer access EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 22.9.2020 22:17:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolDealerAccessEO extends BCcCommonPersistentEO implements BCiProtocolValidityDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.PROTOCOL_DEALER_ACCESS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.PROTOCOL_DEALER_ACCESS_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.PROTOCOL_DEALER_ACCESS_ID_NULLABLE, unique = true)
	private BCcDataId protocolDealerAccessId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.IS_PARTICULAR_DEALER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.IS_PARTICULAR_DEALER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.IS_PARTICULAR_DEALER_NULLABLE)
	private boolean isParticularDealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_DEALER_ACCESS_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_DEALER_ACCESS_EO.PROTOCOL_DEALER_ACCESS, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolDealerAccessEO> externalProtocolDealerAccessCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_DEALER_ACCESS_HISTORY_EO.PROTOCOL_DEALER_ACCESS, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_DEALER_ACCESS_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolDealerAccessHistoryEO> protocolDealerAccessHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolDealerAccessEO}
	 */
	public BCcProtocolDealerAccessEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolDealerAccessId();
	}

	/**
	 * @return the protocolDealerAccessId
	 */
	public BCcDataId getProtocolDealerAccessId() {
		return protocolDealerAccessId;
	}

	/**
	 * @return the protocol
	 */
	@Override
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the validSince
	 */
	@Override
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @return the effective value of "valid since"
	 */
	@Override
	public Date getEffectiveValidSince() {
		if (validSince != null) {
			return validSince;
		}
		else if (protocol != null) {
			return protocol.getValidSince();
		}
		else {
			return null;
		}
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	@Override
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the effective value of "valid until"
	 */
	@Override
	public Date getEffectiveValidUntil() {
		if (validUntil != null) {
			return validUntil;
		}
		else if (protocol != null) {
			return protocol.getValidUntil();
		}
		else {
			return null;
		}
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the particularDealer
	 */
	public boolean isParticularDealer() {
		return isParticularDealer;
	}

	/**
	 * @param aParticularDealer the particularDealer
	 */
	public void setParticularDealer(boolean aParticularDealer) {
		isParticularDealer = aParticularDealer;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return the externalProtocolDealerAccessCollection
	 */
	public Collection<BCcExternalProtocolDealerAccessEO> getExternalProtocolDealerAccessCollection() {
		return externalProtocolDealerAccessCollection;
	}

	@Override
	public Collection<? extends BCiExternalSystemExportableDataEO<?>> getExternalDataCollection() {
		return getExternalProtocolDealerAccessCollection();
	}

	/**
	 * @return history collection
	 */
	public Collection<BCcProtocolDealerAccessHistoryEO> getProtocolDealerAccessHistoryCollection() {
		return protocolDealerAccessHistoryCollection;
	}
}
