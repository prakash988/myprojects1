package com.bcpraha.prj.sdsc.dal.eo.participation;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDealerAgreementEO}
 * </p>
 * <p>
 * Description: Dealer agreement EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2490 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcDealerAgreementEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_AGREEMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_AGREEMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_AGREEMENT_ID_NULLABLE, unique = true)
	private BCcDataId dealerAgreementId;

	@Nullable(BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_ID_NULLABLE)
	private BCcAgreementEO agreement;

	@Nullable(BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.AGREEMENT_DATE_NULLABLE)
	private Date acceptanceDate;

	@Nullable(BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_USER_ID_NULLABLE)
	private BCcUserEO acceptedByUser;

	@Nullable(BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_DEALER_AGREEMENT_ENTITY.ACCEPTED_BY_DEALER_ID_NULLABLE)
	private BCcDealerEO acceptedByDealer;

	/**
	 * Constructs {@link BCcDealerAgreementEO}
	 */
	public BCcDealerAgreementEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getDealerAgreementId();
	}

	/**
	 * @return the dealerAgreementId
	 */
	public BCcDataId getDealerAgreementId() {
		return dealerAgreementId;
	}

	/**
	 * @return the agreement
	 */
	public BCcAgreementEO getAgreement() {
		return agreement;
	}

	/**
	 * @return Identifier of the agreement
	 */
	public BCcDataId getAgreementId() {
		if (agreement == null) {
			return null;
		}
		else {
			return agreement.getAgreementId();
		}
	}

	/**
	 * @param aAgreement the agreement to set
	 */
	public void setAgreement(BCcAgreementEO aAgreement) {
		agreement = aAgreement;
	}

	/**
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @return identifier of the dealer
	 */
	public BCcDataId getDealerId() {
		if (dealer == null) {
			return null;
		}
		else {
			return dealer.getDealerId();
		}
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * @return the acceptanceDate
	 */
	public Date getAcceptanceDate() {
		return acceptanceDate;
	}

	/**
	 * @param aAcceptanceDate the acceptanceDate to set
	 */
	public void setAcceptanceDate(Date aAcceptanceDate) {
		acceptanceDate = aAcceptanceDate;
	}

	/**
	 * @return accepted by user
	 */
	public BCcUserEO getAcceptedByUser() {
		return acceptedByUser;
	}

	/**
	 * @param aAcceptedByUser accepted by user
	 */
	public void setAcceptedByUser(BCcUserEO aAcceptedByUser) {
		acceptedByUser = aAcceptedByUser;
	}

	/**
	 * @return the acceptedByDealer
	 */
	public BCcDealerEO getAcceptedByDealer() {
		return acceptedByDealer;
	}

	/**
	 * @param aAcceptedByDealer the acceptedByDealer to set
	 */
	public void setAcceptedByDealer(BCcDealerEO aAcceptedByDealer) {
		acceptedByDealer = aAcceptedByDealer;
	}

}
