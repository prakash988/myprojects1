package com.bcpraha.prj.psafs.dal.eo.system;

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
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSalesTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCentralAccountProtocolSalesTypeEO}
 * </p>
 * <p>
 * Description: Central account protocol sales type EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 11.07.2024 13:42
 */
@Entity
@Table(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.SEQUENCE_NAME)
})
public class BCcCentralAccountProtocolSalesTypeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ID_NULLABLE, unique = true)
	private BCcDataId centralAccountProtocolSalesTypeId;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.CENTRAL_ACCOUNT_ID_NULLABLE)
	private BCcCentralAccountEO centralAccount;

	@Nullable(BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE)
	@Type(type = BCcProtocolSalesTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.PROTOCOL_SALES_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_CENTRAL_ACCOUNT_PROTOCOL_SALES_TYPE_ENTITY.PROTOCOL_SALES_TYPE_NULLABLE)
	private BCnProtocolSalesType protocolSalesType;

	@Override
	protected Object getBusinessKey() {
		return centralAccountProtocolSalesTypeId;
	}

	/**
	 * @return the centralAccountProtocolSalesTypeId
	 */
	public BCcDataId getCentralAccountProtocolSalesTypeId() {
		return centralAccountProtocolSalesTypeId;
	}

	/**
	 * @return the centralAccount
	 */
	public BCcCentralAccountEO getCentralAccount() {
		return centralAccount;
	}

	/**
	 * @param aCentralAccount the centralAccount
	 */
	public void setCentralAccount(BCcCentralAccountEO aCentralAccount) {
		centralAccount = aCentralAccount;
	}

	/**
	 * @return the protocolSalesType
	 */
	public BCnProtocolSalesType getProtocolSalesType() {
		return protocolSalesType;
	}

	/**
	 * @param aProtocolSalesType the protocolSalesType
	 */
	public void setProtocolSalesType(BCnProtocolSalesType aProtocolSalesType) {
		protocolSalesType = aProtocolSalesType;
	}
}
