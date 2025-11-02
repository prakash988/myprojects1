package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnTrophySaleEvaluationState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcTrophySaleEvaluationStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcEnhancedTrophySaleEvaluationEO}
 * </p>
 * <p>
 * Description: Enhanced trophy sale evaluation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.02.2020 8:53
 */
@Entity
@Table(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.ENTITY_NAME)
public class BCcEnhancedTrophySaleEvaluationEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId trophySaleEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SE_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcTrophySaleEvaluationGroupEO trophySaleEvaluationGroup;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_TROPHY_SE_GROUP_ENTITY.TROPHY_SE_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId trophySaleEvaluationGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcSaleEvaluationEO saleEvaluation;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.SALE_EVALUATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId saleEvaluationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcSalesmanEO salesman;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.MASTER_SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcSalesmanEO masterSalesman;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.MASTER_SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId masterSalesmanId;

	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.COMMISSION_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String commissionNumber;

	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.COMMISSION_YEAR_FIELD_NAME, insertable = false, updatable = false)
	private Integer commissionYear;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.REGISTRATION_DATE_FIELD_NAME, insertable = false, updatable = false)
	private Date registrationDate;

	@Type(type = BCcTrophySaleEvaluationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.TROPHY_SALE_EVALUATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnTrophySaleEvaluationState trophySaleEvaluationState;

	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer points;

	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer coins;

	@Column(name = BCcgMetadata.V_ENH_TROPHY_SALE_EVALUATION_ENTITY.LOTTERY_TICKETS_FIELD_NAME, insertable = false, updatable = false)
	private Integer lotteryTickets;

	@Override
	protected Object getBusinessKey() {
		return getTrophySaleEvaluationId();
	}

	/**
	 * @return the trophySaleEvaluationId
	 */
	public BCcDataId getTrophySaleEvaluationId() {
		return trophySaleEvaluationId;
	}

	/**
	 * @return the trophySaleEvaluationGroup
	 */
	public BCcTrophySaleEvaluationGroupEO getTrophySaleEvaluationGroup() {
		return trophySaleEvaluationGroup;
	}

	/**
	 * @return the trophySaleEvaluationGroupId
	 */
	public BCcDataId getTrophySaleEvaluationGroupId() {
		return trophySaleEvaluationGroupId;
	}

	/**
	 * @return the saleEvaluation
	 */
	public BCcSaleEvaluationEO getSaleEvaluation() {
		return saleEvaluation;
	}

	/**
	 * @return the saleEvaluationId
	 */
	public BCcDataId getSaleEvaluationId() {
		return saleEvaluationId;
	}

	/**
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	/**
	 * @return the masterSalesman
	 */
	public BCcSalesmanEO getMasterSalesman() {
		return masterSalesman;
	}

	/**
	 * @return the masterSalesmanId
	 */
	public BCcDataId getMasterSalesmanId() {
		return masterSalesmanId;
	}

	/**
	 * @return the commissionNumber
	 */
	public String getCommissionNumber() {
		return commissionNumber;
	}

	/**
	 * @return the commissionYear
	 */
	public Integer getCommissionYear() {
		return commissionYear;
	}

	/**
	 * @return the registrationDate
	 */
	public Date getRegistrationDate() {
		return registrationDate;
	}

	/**
	 * @return the trophySaleEvaluationState
	 */
	public BCnTrophySaleEvaluationState getTrophySaleEvaluationState() {
		return trophySaleEvaluationState;
	}

	/**
	 * @return the points
	 */
	public Integer getPoints() {
		return points;
	}

	/**
	 * @return the coins
	 */
	public Integer getCoins() {
		return coins;
	}

	/**
	 * @return the lotteryTickets
	 */
	public Integer getLotteryTickets() {
		return lotteryTickets;
	}
}
