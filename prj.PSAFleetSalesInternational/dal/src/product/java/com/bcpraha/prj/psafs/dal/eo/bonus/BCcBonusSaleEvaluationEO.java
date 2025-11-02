package com.bcpraha.prj.psafs.dal.eo.bonus;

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
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusSalesEvaluationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.bonus.BCcBonusSaleEvaluationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcBonusSaleEvaluationEO}
 * </p>
 * <p>
 * Description: Bonus sale evaluation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.08.2021 10:41
 */
@Entity
@Table(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
})
public class BCcBonusSaleEvaluationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_SALE_EVALUATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_SALE_EVALUATION_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_SALE_EVALUATION_ID_NULLABLE, unique = true)
	private BCcDataId bonusSaleEvaluationId;

	@Nullable(BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.BONUS_ID_NULLABLE)
	private BCcBonusEO bonus;

	@Nullable(BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SALE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SALE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SALE_ID_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.SALE_ID_NULLABLE)
	private BCcSaleEO sale;

	@Nullable(BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.EVALUATION_TYPE_NULLABLE)
	@Type(type = BCcBonusSaleEvaluationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.EVALUATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.EVALUATION_TYPE_NULLABLE)
	private BCnBonusSalesEvaluationType evaluationType;

	@Nullable(BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.EVALUATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.EVALUATED_AT_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.EVALUATED_AT_NULLABLE)
	private Date evaluatedAt;

	@Nullable(BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DBO_BONUS_SALE_EVALUATION_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@OneToMany(mappedBy = BCcgEntityMetadata.BONUS_PAYMENT_EO.BONUS_SALE_EVALUATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcBonusPaymentEO> bonusPaymentCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getBonusSaleEvaluationId();
	}

	/**
	 * @return the bonus sales evaluation identifier
	 */
	public BCcDataId getBonusSaleEvaluationId() {
		return bonusSaleEvaluationId;
	}

	/**
	 * @return the bonus
	 */
	public BCcBonusEO getBonus() {
		return bonus;
	}

	/**
	 * @param aBonus the bonus
	 */
	public void setBonus(BCcBonusEO aBonus) {
		bonus = aBonus;
	}

	/**
	 * @return the sale
	 */
	public BCcSaleEO getSale() {
		return sale;
	}

	/**
	 * @param aSale the sale
	 */
	public void setSale(BCcSaleEO aSale) {
		sale = aSale;
	}

	/**
	 * @return the evaluationType
	 */
	public BCnBonusSalesEvaluationType getEvaluationType() {
		return evaluationType;
	}

	/**
	 * @param aEvaluationType the evaluationType
	 */
	public void setEvaluationType(BCnBonusSalesEvaluationType aEvaluationType) {
		evaluationType = aEvaluationType;
	}

	/**
	 * @return the evaluatedAt
	 */
	public Date getEvaluatedAt() {
		return evaluatedAt;
	}

	/**
	 * @param aEvaluatedAt the evaluatedAt
	 */
	public void setEvaluatedAt(Date aEvaluatedAt) {
		evaluatedAt = aEvaluatedAt;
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
	 * @return bonus payment collection
	 */
	public Collection<BCcBonusPaymentEO> getBonusPaymentCollection() {
		return bonusPaymentCollection;
	}
}
