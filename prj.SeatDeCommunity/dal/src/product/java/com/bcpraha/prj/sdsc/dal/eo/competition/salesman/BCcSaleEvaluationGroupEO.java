package com.bcpraha.prj.sdsc.dal.eo.competition.salesman;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSaleEvaluationType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleBrand;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcSaleEvaluationTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.sale.BCcSaleBrandTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotterySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.trophy.BCcTrophySaleEvaluationGroupEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcSaleEvaluationGroupEO}</p>
 * <p>Description: Sale evaluation group EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SEQUENCE_NAME)
})
public class BCcSaleEvaluationGroupEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_NULLABLE, unique = true)
	private BCcDataId saleEvaluationGroupId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.COMPETITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.COMPETITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.COMPETITION_ID_NULLABLE)
	private BCcSalesCompetitionEO salesCompetition;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_CODE_NULLABLE, length = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_CODE_LENGTH)
	private String saleEvaluationCode;

	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_TYPE_NULLABLE, length = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_TYPE_LENGTH)
	@Type(type = BCcSaleEvaluationTypeEnumUserType.PATH)
	private BCnSaleEvaluationType saleEvaluationType;

	@Type(type = BCcSaleBrandTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_BRAND_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_BRAND_NULLABLE, length = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_BRAND_LENGTH)
	private BCnSaleBrand saleBrand;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALESMAN_REG_START_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALESMAN_REG_START_DATE_NULLABLE)
	private Date salesmanRegistrationStartDate;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALESMAN_REG_END_DATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALESMAN_REG_END_DATE_NULLABLE)
	private Date salesmanRegistrationEndDate;

	@OneToMany(mappedBy = BCcgEntityMetadata.SALE_EVALUATION_PERIOD_EO.SALE_EVALUATION_GROUP, fetch = FetchType.LAZY)
	private final Collection<BCcSaleEvaluationPeriodEO> saleEvaluationPeriodCollection = new HashSet<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.SALESMAN_GROUP_DEFINITION_EO.SALE_EVALUATION_GROUP, fetch = FetchType.LAZY)
	private final Collection<BCcSalesmanGroupDefinitionEO> salesmanGroupDefinitionCollection = new HashSet<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.TROPHY_SALE_EVALUATION_GROUP_EO.SALE_EVALUATION_GROUP, fetch = FetchType.LAZY)
	@OrderBy(BCcgEntityMetadata.TROPHY_SALE_EVALUATION_GROUP_EO.TROPHY_GROUP_NUMBER)
	private final Collection<BCcTrophySaleEvaluationGroupEO> trophySaleEvaluationGroupCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_SALE_EVALUATION_GROUP_EO.SALE_EVALUATION_GROUP, fetch = FetchType.LAZY)
	private final Collection<BCcLotterySaleEvaluationGroupEO> lotterySaleEvaluationGroupCollection = new ArrayList<>();

//	@OneToMany(mappedBy = BCcgEntityMetadata.DUEL_SALE_EVALUATION_GROUP_EO.SALE_EVALUATION_GROUP, fetch = FetchType.LAZY)
//	private Collection<BCcDuelSaleEvaluationGroupEO> duelSaleEvaluationGroupCollection = new ArrayList<BCcDuelSaleEvaluationGroupEO>();

	/**
	 * Constructs {@link BCcSaleEvaluationGroupEO}
	 */
	public BCcSaleEvaluationGroupEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSaleEvaluationGroupId();
	}

	/**
	 * @return the saleEvaluationGroupId
	 */
	public BCcDataId getSaleEvaluationGroupId() {
		return saleEvaluationGroupId;
	}

	/**
	 * @return the salesCompetition
	 */
	public BCcSalesCompetitionEO getSalesCompetition() {
		return salesCompetition;
	}

	/**
	 * @param aSalesCompetition the salesCompetition to set
	 */
	public void setSalesCompetition(BCcSalesCompetitionEO aSalesCompetition) {
		salesCompetition = aSalesCompetition;
	}

	/**
	 * @return the salesCompetitionId
	 */
	public BCcDataId getSalesCompetitionId() {
		if (salesCompetition == null) {
			return null;
		}
		else {
			return salesCompetition.getCompetitionId();
		}
	}

	/**
	 * @return the saleEvaluationCode
	 */
	public String getSaleEvaluationCode() {
		return saleEvaluationCode;
	}

	/**
	 * @param aSaleEvaluationCode the saleEvaluationCode to set
	 */
	public void setSaleEvaluationCode(String aSaleEvaluationCode) {
		saleEvaluationCode = aSaleEvaluationCode;
	}

	/**
	 * @return the saleEvaluationType
	 */
	public BCnSaleEvaluationType getSaleEvaluationType() {
		return saleEvaluationType;
	}

	/**
	 * @param aSaleEvaluationType the saleEvaluationType to set
	 */
	public void setSaleEvaluationType(BCnSaleEvaluationType aSaleEvaluationType) {
		saleEvaluationType = aSaleEvaluationType;
	}

	/**
	 * @return sale brand
	 */
	public BCnSaleBrand getSaleBrand() {
		return saleBrand;
	}

	/**
	 * @param aSalesBrand sale brand
	 */
	public void setSaleBrand(BCnSaleBrand aSalesBrand) {
		saleBrand = aSalesBrand;
	}

	/**
	 * @return the salesmanRegistrationStartDate
	 */
	public Date getSalesmanRegistrationStartDate() {
		return salesmanRegistrationStartDate;
	}

	/**
	 * @param aSalesmanRegistrationStartDate the salesmanRegistrationStartDate to set
	 */
	public void setSalesmanRegistrationStartDate(Date aSalesmanRegistrationStartDate) {
		salesmanRegistrationStartDate = aSalesmanRegistrationStartDate;
	}

	/**
	 * @return the salesmanRegistrationEndDate
	 */
	public Date getSalesmanRegistrationEndDate() {
		return salesmanRegistrationEndDate;
	}

	/**
	 * @param aSalesmanRegistrationEndDate the salesmanRegistrationEndDate to set
	 */
	public void setSalesmanRegistrationEndDate(Date aSalesmanRegistrationEndDate) {
		salesmanRegistrationEndDate = aSalesmanRegistrationEndDate;
	}

	/**
	 * @return the saleEvaluationPeriodCollection
	 */
	public Collection<BCcSaleEvaluationPeriodEO> getSaleEvaluationPeriodCollection() {
		return saleEvaluationPeriodCollection;
	}

	/**
	 * @return the salesmanGroupDefinitionCollection
	 */
	public Collection<BCcSalesmanGroupDefinitionEO> getSalesmanGroupDefinitionCollection() {
		return salesmanGroupDefinitionCollection;
	}

	/**
	 * @return the trophySaleEvaluationGroupCollection
	 */
	public Collection<BCcTrophySaleEvaluationGroupEO> getTrophySaleEvaluationGroupCollection() {
		return trophySaleEvaluationGroupCollection;
	}

	/**
	 * @return the lotterySaleEvaluationGroupCollection
	 */
	public Collection<BCcLotterySaleEvaluationGroupEO> getLotterySaleEvaluationGroupCollection() {
		return lotterySaleEvaluationGroupCollection;
	}
//
//	/**
//	 * @return the duelSaleEvaluationGroupCollection
//	 */
//	public Collection<BCcDuelSaleEvaluationGroupEO> getDuelSaleEvaluationGroupCollection() {
//		return duelSaleEvaluationGroupCollection;
//	}

}
