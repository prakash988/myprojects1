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
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCustomerSubsidiaryAccessEO}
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCustomerSubsidiaryAccessEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ID_NULLABLE, unique = true)
	private BCcDataId protocolCustomerSubsidiaryAccessId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CUSTOMER_SUBSIDIARY_ACCESS_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	/**
	 * Constructs {@link BCcProtocolCustomerSubsidiaryAccessEO}
	 */
	public BCcProtocolCustomerSubsidiaryAccessEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCustomerSubsidiaryAccessId();
	}

	/**
	 * @return the protocolCustomerSubsidiaryAccessId
	 */
	public BCcDataId getProtocolCustomerSubsidiaryAccessId() {
		return protocolCustomerSubsidiaryAccessId;
	}

	/**
	 * @return the protocol
	 */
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
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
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
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}
}
