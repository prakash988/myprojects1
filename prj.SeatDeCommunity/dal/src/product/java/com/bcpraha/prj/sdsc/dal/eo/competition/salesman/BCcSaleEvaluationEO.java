package com.bcpraha.prj.sdsc.dal.eo.competition.salesman;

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
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcPresaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSaleEvaluationEO}
 * </p>
 * <p>
 * Description: Sale evaluation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1346 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId saleEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE)
	private BCcSaleEvaluationGroupEO saleEvaluationGroup;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_REGISTRATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_REGISTRATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_REGISTRATION_ID_NULLABLE)
	private BCcSaleRegistrationEO saleRegistration;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.PRESALE_REGISTRATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.PRESALE_REGISTRATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.PRESALE_REGISTRATION_ID_NULLABLE)
	private BCcPresaleRegistrationEO presaleRegistration;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.POINTS_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.POINTS_NULLABLE)
	private Integer points;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.COINS_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.COINS_NULLABLE)
	private Integer coins;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_NULLABLE)
	private Integer lotteryTickets;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.CANCELED_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.CANCELED_NULLABLE)
	private boolean canceled;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.CANCEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.CANCEL_DESCRIPTION_NULLABLE)
	private String cancelDescription;

	/**
	 * Constructs {@link BCcSaleEvaluationEO}
	 */
	public BCcSaleEvaluationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSaleEvaluationId();
	}

	/**
	 * @return the saleEvaluationId
	 */
	public BCcDataId getSaleEvaluationId() {
		return saleEvaluationId;
	}

	/**
	 * @return the saleEvaluationGroup
	 */
	public BCcSaleEvaluationGroupEO getSaleEvaluationGroup() {
		return saleEvaluationGroup;
	}

	/**
	 * @param aSaleEvaluationGroup the saleEvaluationGroup to set
	 */
	public void setSaleEvaluationGroup(BCcSaleEvaluationGroupEO aSaleEvaluationGroup) {
		saleEvaluationGroup = aSaleEvaluationGroup;
	}

	/**
	 * @return the saleEvaluationGroupId
	 */
	public BCcDataId getSaleEvaluationGroupId() {
		if (saleEvaluationGroup == null) {
			return null;
		}
		else {
			return saleEvaluationGroup.getSaleEvaluationGroupId();
		}
	}

	/**
	 * @return the saleRegistration
	 */
	public BCcSaleRegistrationEO getSaleRegistration() {
		return saleRegistration;
	}

	/**
	 * @param aSaleRegistration the saleRegistration to set
	 */
	public void setSaleRegistration(BCcSaleRegistrationEO aSaleRegistration) {
		saleRegistration = aSaleRegistration;
	}

	/**
	 * @return the saleRegistrationId
	 */
	public BCcDataId getSaleRegistrationId() {
		if (saleRegistration == null) {
			return null;
		}
		else {
			return saleRegistration.getSaleRegistrationId();
		}
	}

	/**
	 * @return the presaleRegistration
	 */
	public BCcPresaleRegistrationEO getPresaleRegistration() {
		return presaleRegistration;
	}

	/**
	 * @param aPresaleRegistration the presaleRegistration to set
	 */
	public void setPresaleRegistration(BCcPresaleRegistrationEO aPresaleRegistration) {
		presaleRegistration = aPresaleRegistration;
	}

	/**
	 * @return the presaleRegistrationId
	 */
	public BCcDataId getPresaleRegistrationId() {
		if (presaleRegistration == null) {
			return null;
		}
		else {
			return presaleRegistration.getPresaleRegistrationId();
		}
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @param aPoints the points to set
	 */
	public void setPoints(Integer aPoints) {
		points = aPoints;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @param aCoins the coins to set
	 */
	public void setCoins(Integer aCoins) {
		coins = aCoins;
	}

	/**
	 * @return the lotteryTickets
	 */
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}

	/**
	 * @param aLotteryTickets the lotteryTickets to set
	 */
	public void setLotteryTickets(Integer aLotteryTickets) {
		lotteryTickets = aLotteryTickets;
	}

	/**
	 * @return the canceled
	 */
	public boolean isCanceled() {
		return canceled;
	}

	/**
	 * @param aCanceled the canceled to set
	 */
	public void setCanceled(boolean aCanceled) {
		canceled = aCanceled;
	}

	/**
	 * @return the cancelDescription
	 */
	public String getCancelDescription() {
		return cancelDescription;
	}

	/**
	 * @param aCancelDescription the cancelDescription to set
	 */
	public void setCancelDescription(String aCancelDescription) {
		cancelDescription = aCancelDescription;
	}

}
