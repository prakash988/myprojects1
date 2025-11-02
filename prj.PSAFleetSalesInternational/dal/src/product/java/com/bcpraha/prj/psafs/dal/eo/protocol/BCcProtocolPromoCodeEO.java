package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolPromoCodeEO}
 * </p>
 * <p>
 * Description: Protocol promo code EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 3.9.2020 8:29:58
 */

@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolPromoCodeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROTOCOL_PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROTOCOL_PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROTOCOL_PROMO_CODE_ID_NULLABLE, unique = true)
	private BCcDataId protocolPromoCodeId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_PROTOCOL_PROMO_CODE_EO.PROTOCOL_PROMO_CODE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalProtocolPromoCodeEO> externalProtocolPromoCodeCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcProtocolPromoCodeEO}
	 */
	public BCcProtocolPromoCodeEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolPromoCodeId();
	}

	/**
	 * @return the protocolPromoCodeId
	 */
	public BCcDataId getProtocolPromoCodeId() {
		return protocolPromoCodeId;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol to set
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the promoCode
	 */
	public BCcPromoCodeEO getPromoCode() {
		return promoCode;
	}

	/**
	 * @param aPromoCode the promoCode
	 */
	public void setPromoCode(BCcPromoCodeEO aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * @return the externalProtocolPromoCodeCollection
	 */
	public Collection<BCcExternalProtocolPromoCodeEO> getExternalProtocolPromoCodeCollection() {
		return externalProtocolPromoCodeCollection;
	}
}
