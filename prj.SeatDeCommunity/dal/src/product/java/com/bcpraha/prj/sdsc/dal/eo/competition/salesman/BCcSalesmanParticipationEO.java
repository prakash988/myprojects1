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
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanTypeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcSalesmanParticipationEO}</p>
 * <p>Description: Salesman participation EO</p>
 * <p>Copyright: Copyright (c) 2010 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1661 $
 * @date 15.12.2010 14:14:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SEQUENCE_NAME)
})
public class BCcSalesmanParticipationEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_PARTICIPATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_PARTICIPATION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_PARTICIPATION_ID_NULLABLE, unique = true)
	private BCcDataId salesmanParticipationId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.COMPETITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.COMPETITION_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.COMPETITION_ID_NULLABLE)
	private BCcSalesCompetitionEO salesCompetition;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_ID_NULLABLE)
	private BCcSalesmanEO salesman;

	@Column(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_TYPE_NULLABLE, length = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.SALESMAN_TYPE_LENGTH)
	@Type(type = BCcSalesmanTypeEnumUserType.PATH)
	private BCnSalesmanType salesmanType;

	@Column(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.CANCELED_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.CANCELED_NULLABLE)
	private boolean canceled;

	@Column(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.CANCEL_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.CANCEL_DESCRIPTION_NULLABLE)
	private String cancelDescription;

	@Column(name = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSC_SALESMAN_PARTICIPATION_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	/**
	 * Constructs {@link BCcSalesmanParticipationEO}
	 */
	public BCcSalesmanParticipationEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getSalesmanParticipationId();
	}

	/**
	 * @return the salesmanParticipationId
	 */
	public BCcDataId getSalesmanParticipationId() {
		return salesmanParticipationId;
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
	 * Gets identifier of the competition
	 *
	 * @return identifier of the competition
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
	 * @return the salesman
	 */
	public BCcSalesmanEO getSalesman() {
		return salesman;
	}

	/**
	 * @param aSalesman the salesman to set
	 */
	public void setSalesman(BCcSalesmanEO aSalesman) {
		salesman = aSalesman;
	}

	/**
	 * Gets identifier of the salesman
	 *
	 * @return identifier of the salesman
	 */
	public BCcDataId getSalesmanId() {
		if (salesman == null) {
			return null;
		}
		else {
			return salesman.getSalesmanId();
		}
	}

	/**
	 * @return the salesmanType
	 */
	public BCnSalesmanType getSalesmanType() {
		return salesmanType;
	}

	/**
	 * @param aSalesmanType the salesmanType to set
	 */
	public void setSalesmanType(BCnSalesmanType aSalesmanType) {
		salesmanType = aSalesmanType;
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

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active to set
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

}
