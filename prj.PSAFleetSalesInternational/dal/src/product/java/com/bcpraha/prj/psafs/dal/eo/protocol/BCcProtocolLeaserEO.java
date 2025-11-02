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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCiExternalSystemExportableDataEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolLeaserEO}
 * </p>
 * <p>
 * Description: Protocol leaser EO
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
 * @date 8.10.2020 17:29:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolLeaserEO extends BCcCommonPersistentEO implements BCiProtocolValidityDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.PROTOCOL_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.PROTOCOL_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.PROTOCOL_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId protocolLeaserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.CUSTOMER_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE)
	private BCcCustomerLeaserEO customerLeaser;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_LEASER_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_LEASER_EO.PROTOCOL_LEASER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolLeaserEO> externalProtocolLeaserCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_LEASER_HISTORY_EO.PROTOCOL_LEASER, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.PROTOCOL_LEASER_HISTORY_EO.CHANGED_AT)
	private final Collection<BCcProtocolLeaserHistoryEO> protocolLeaserHistoryCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolLeaserEO}
	 */
	public BCcProtocolLeaserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolLeaserId();
	}

	/**
	 * @return the protocolLeaserId
	 */
	public BCcDataId getProtocolLeaserId() {
		return protocolLeaserId;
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
	 * @return the customerLeaser
	 */
	public BCcCustomerLeaserEO getCustomerLeaser() {
		return customerLeaser;
	}

	/**
	 * @param aCustomerLeaser the customerLeaser
	 */
	public void setCustomerLeaser(BCcCustomerLeaserEO aCustomerLeaser) {
		customerLeaser = aCustomerLeaser;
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
	 * @return the externalProtocolLeaserCollection
	 */
	public Collection<BCcExternalProtocolLeaserEO> getExternalProtocolLeaserCollection() {
		return externalProtocolLeaserCollection;
	}

	@Override
	public Collection<? extends BCiExternalSystemExportableDataEO<?>> getExternalDataCollection() {
		return getExternalProtocolLeaserCollection();
	}

	/**
	 * @return protocol leaser history
	 */
	public Collection<BCcProtocolLeaserHistoryEO> getProtocolLeaserHistoryCollection() {
		return protocolLeaserHistoryCollection;
	}
}
