package com.bcpraha.prj.psafs.bl.facade.customer.contract.workflow;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import javax.validation.ConstraintViolationException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.nlfsa.BCcNLambdaFinalStateAutomaton;
import com.bcpraha.common.test.nlfsa.BCiNLambdaFinalStateAutomaton;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerContractFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerFacade;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCcgdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCiCustomerProfileDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.BCigdChangedCustomerProfileDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractConditionBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdChangedCustomerContractITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractAdvertisingSubsidyITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCigdCustomerContractCarModelBonusITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCnCustomerContractAdvertisingSubsidyAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCcgdChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCcgdChangedVehicleSegmentValueITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCiVehicleSegmentItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCigdChangedVehicleSegmentItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.fleet.BCigdChangedVehicleSegmentValueITO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionCarModelBonusEO;

/**
 * <p>
 * Title: {@link BCtcCustomerContractWorkflowTest}
 * </p>
 * <p>
 * Description: Tests workflow cases for customer contracts
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 21. 1. 2014 11:48:49
 */
public class BCtcCustomerContractWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	@Autowired
	private BCiCustomerContractFacade customerContractFacade;

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider1")
	public Iterator<Object[]> provideData1() {

		List<Object[]> data = new LinkedList<>();

		BCcCustomerContractWorkflowBuilder ccwfb = new BCcCustomerContractWorkflowBuilder();

		if (BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED) {

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(38L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() + "+");
				}
			}, BCxInvalidDataException.class);

			ccwfb.addStep(
					new
							BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.KEY_ACCOUNT_MANAGER),
					BCxInvalidDataException.class);

			ccwfb.addStep(new
					BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.B2B_SMALL_FLEET));

			ccwfb.addStep(
					new
							BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.DEALER),
					AccessDeniedException.class);

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ZIMMER_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonus(aCustomerContractBonusITO, aCurrentData, false);
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setValidSince(null);
				}
			}, ConstraintViolationException.class);

			ccwfb.addStep(
					new BCcCustomerContractStateModificationCommand(
							BCnCustomerContractState.CANCELED,
							BCnUserRole.DEALER),
					BCxInvalidDataException.class);

			ccwfb.addStep(
					new BCcCustomerContractStateModificationCommand(
							BCnCustomerContractState.SENT_TO_CUSTOMER,
							BCnUserRole.BACK_OFFICE),
					BCxInvalidDataException.class);

			ccwfb.addStep(
					new BCcCustomerContractStateModificationCommand(
							BCnCustomerContractState.EXPIRED,
							BCnUserRole.KEY_ACCOUNT_MANAGER),
					BCxInvalidDataException.class);

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ASSMANN_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonus(aCustomerContractBonusITO, aCurrentData, true);
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList =
							Collections.emptyList();

					aChangedCustomerContractITO.setAdvertisingSubsidy(true);
					aChangedCustomerContractITO.setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType.EURO);
					aChangedCustomerContractITO.setAdvertisingSubsidyAssignmentType(BCnCustomerContractAdvertisingSubsidyAssignmentType.ALL_CAR_MODELS);
					aChangedCustomerContractITO.setGlobalAdvertisingSubsidy(BigDecimal.valueOf(123));
					aChangedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
					aChangedCustomerContractITO.setDealerNumberForCustomer("X1X2X3");
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					modifyCustomerContractAdvertisingSubsidy(aChangedCustomerContractITO);
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonus(aCustomerContractBonusITO, aCurrentData, true);
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList =
							Collections.emptyList();

					aChangedCustomerContractITO.setAdvertisingSubsidy(true);
					aChangedCustomerContractITO.setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType.EURO);
					aChangedCustomerContractITO.setAdvertisingSubsidyAssignmentType(BCnCustomerContractAdvertisingSubsidyAssignmentType.ALL_CAR_MODELS);
					aChangedCustomerContractITO.setGlobalAdvertisingSubsidy(BigDecimal.valueOf(123));
					aChangedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
					aChangedCustomerContractITO.setDealerNumberForCustomer("X1X2X3");
				}
			});

			ccwfb.addStep(new
					BCcCustomerContractStateModificationCommand(
					BCnCustomerContractState.RELEASED,
					null));

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.TASSNER_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() + " INTERNAL COMMENT!");
				}
			});

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + " COMMENT!");
				}
			});

			ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

			data.add(new Object[] {
					ccwfb.toWorkflowQueue(), null, null
			});

			ccwfb.clear();
		}

		// -------------------

		if (BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED) {

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(38L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

			ccwfb.addStep(new
					BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.B2B_SMALL_FLEET));

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ZIMMER_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
					aChangedCustomerContractITO.setInternalComment(aCurrentData.getInternalComment() + "+");
				}
			});

			ccwfb.addStep(
					new BCcCustomerContractStateModificationCommand(
							BCnCustomerContractState.RELEASED,
							null));

			ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

			data.add(new Object[] {
					ccwfb.toWorkflowQueue(), null, null
			});

			ccwfb.clear();

		}

		// -------------------

		if (BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED) {

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(38L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(2), null);
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, null, BigDecimal.valueOf(11));
				}
			}, BCxInvalidDataException.class);

			ccwfb.addStep(
					new
							BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.KEY_ACCOUNT_MANAGER),
					BCxInvalidDataException.class);

			ccwfb.addStep(
					new BCcCustomerContractStateModificationCommand(
							BCnCustomerContractState.RELEASED,
							BCnUserRole.B2B_SMALL_FLEET),
					BCxInvalidDataException.class);

			ccwfb.addStep(new
					BCcCustomerContractResponsibleUserRoleModificationCommand(BCnUserRole.B2B_SMALL_FLEET));

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ZIMMER_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(-1),
							BigDecimal.valueOf(11));
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			}, BCxLocalizableException.class);

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(1), BigDecimal.valueOf(1));
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			}, BCxLocalizableException.class);

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(4),
							BigDecimal.valueOf(2.5));
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			}, BCxLocalizableException.class);

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(3),
							null);
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			}, BCxLocalizableException.class);

			ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

			data.add(new Object[] {
					ccwfb.toWorkflowQueue(), null, null
			});

			ccwfb.clear();

		}

		// -----

		ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.KING_PEUGEOT));

		ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
				BCsFacadeTestUtils.createCustomerId(1L),
				BCsFacadeTestUtils.createCustomerContractTypeId(6L),
				BCnCustomerContractState.RECOMMENDED,
				BCnUserRole.KEY_ACCOUNT_MANAGER));

		ccwfb.addStep(new BCcCustomerContractModificationCommand() {

			@Override
			public void modifyCustomerContractBonusITO(
					BCigdCustomerContractBonusITO aCustomerContractBonusITO,
					BCiCustomerContractBonusOTO aCurrentData) {

				modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(2), null);
			}

			@Override
			public void modifyChangedCustomerContractITO(
					BCigdChangedCustomerContractITO aChangedCustomerContractITO,
					BCiCustomerContractDetailOTO aCurrentData) {

				aChangedCustomerContractITO.setContractState(BCnCustomerContractState.REFUSED);
			}
		});

		ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				ccwfb.toWorkflowQueue(), null, null
		});

		ccwfb.clear();

		// -----

		if (BCsCommonConsts.IS_DEALER_ACCESS_SUPPORTED) {

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(38L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(-2), null);
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			});

			ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

			data.add(new Object[] {
					ccwfb.toWorkflowQueue(), null, null
			});

			ccwfb.clear();

			// -----

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(40L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(2), null);
				}

			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(2), null);
				}

			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			}, BCxInvalidDataException.class);

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.APPLIED);
					aChangedCustomerContractITO.setResponsibleUserRole(BCnUserRole.B2B_SMALL_FLEET);
				}
			});

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.ZIMMER_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			}, BCxLocalizableException.class);

			ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

			data.add(new Object[] {
					ccwfb.toWorkflowQueue(), null, null
			});
			ccwfb.clear();

			// ----- b2b head workflow

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.WOLF_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
					BCsFacadeTestUtils.createCustomerId(2L),
					BCsFacadeTestUtils.createCustomerContractTypeId(38L),
					BCnCustomerContractState.APPLIED,
					BCnUserRole.DEALER));

			ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.RIEBER_PEUGEOT));

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setComment(aCurrentData.getComment() + "+");
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.BACK_OFFICE_PROCESSING);
					aChangedCustomerContractITO.setResponsibleUserRole(BCnUserRole.HEAD_OF_B2B_SMALL_FLEET);
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyCustomerContractBonusITO(
						BCigdCustomerContractBonusITO aCustomerContractBonusITO,
						BCiCustomerContractBonusOTO aCurrentData) {

					modifyBonus(aCustomerContractBonusITO, aCurrentData, true);
				}

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList =
							Collections.emptyList();

					aChangedCustomerContractITO.setAdvertisingSubsidy(true);
					aChangedCustomerContractITO.setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType.EURO);
					aChangedCustomerContractITO.setAdvertisingSubsidyAssignmentType(BCnCustomerContractAdvertisingSubsidyAssignmentType.ALL_CAR_MODELS);
					aChangedCustomerContractITO.setGlobalAdvertisingSubsidy(BigDecimal.valueOf(123));
					aChangedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
					aChangedCustomerContractITO.setDealerNumberForCustomer("X1X2X3");
				}
			});

			ccwfb.addStep(new BCcCustomerContractModificationCommand() {

				@Override
				public void modifyChangedCustomerContractITO(
						BCigdChangedCustomerContractITO aChangedCustomerContractITO,
						BCiCustomerContractDetailOTO aCurrentData) {

					aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				}
			});

			ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

			data.add(new Object[] {
					ccwfb.toWorkflowQueue(), null, null
			});

			ccwfb.clear();

		}

		// creation of the "Sonderzusage"

		ccwfb.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_PEUGEOT));

		ccwfb.addStep(new BCcCustomerContractCreationConfigurableCommand(
				BCsFacadeTestUtils.createCustomerId(3L),
				BCsFacadeTestUtils.createCustomerContractTypeId(46L),
				BCnCustomerContractState.BACK_OFFICE_PROCESSING,
				BCnUserRole.BACK_OFFICE) {

			@Override
			public BCcDataId execute(Void aParam) {

				BCiCustomerFacade customerFacade = BCsCustomerContractWorkflowHelper.getCustomerFacade();

				BCiCustomerProfileDataOTO customerProfileDataOTO = customerFacade.getCustomerProfileData(this.provideCustomerId());

				List<BCiVehicleSegmentItemOTO> vehicleSegmentList = customerProfileDataOTO.getVehicleSegmentList();

				List<BCiChangedVehicleSegmentItemITO> changedVehicleSegmentList = new ArrayList<>();
				for (BCiVehicleSegmentItemOTO vehicleSegmentItemOTO : vehicleSegmentList) {
					BCigdChangedVehicleSegmentItemITO changedVehicleSegmentItemITO = new BCcgdChangedVehicleSegmentItemITO();
					changedVehicleSegmentItemITO.setVehicleSegmentId(vehicleSegmentItemOTO.getVehicleSegmentId());
					changedVehicleSegmentItemITO.setTotalVehicleCount(2);
					changedVehicleSegmentItemITO.setMandantVehicleCount(1);

					changedVehicleSegmentList.add(changedVehicleSegmentItemITO);
				}

				BCigdChangedVehicleSegmentValueITO estimatedVehicleCountITO = new BCcgdChangedVehicleSegmentValueITO();
				estimatedVehicleCountITO.setTotalVehicleCount(null);
				estimatedVehicleCountITO.setMandantVehicleCount(null);

				BCigdChangedCustomerProfileDataITO changedCustomerProfileDataITO = new BCcgdChangedCustomerProfileDataITO();
				changedCustomerProfileDataITO.setCustomerId(customerProfileDataOTO.getCustomerId());
				changedCustomerProfileDataITO.setCustomerBranchId(customerProfileDataOTO.getCustomerBranch().getId());
				changedCustomerProfileDataITO.setEmployeeCount(10);
				changedCustomerProfileDataITO.setPrivateVehicleLifetime(2);
				changedCustomerProfileDataITO.setAnnualPrivateVehicleMileage(15000);
				changedCustomerProfileDataITO.setCommercialVehicleLifetime(1);
				changedCustomerProfileDataITO.setAnnualCommercialVehicleMileage(25000);
				changedCustomerProfileDataITO.setVehicleAnnualDemand(5);
				changedCustomerProfileDataITO.setVehicleAnnualDemandForMandant(3);
				changedCustomerProfileDataITO.setFinancingTypeId(null);
				changedCustomerProfileDataITO.setFinancingProviderId(null);
				changedCustomerProfileDataITO.setVehicleSegmentList(changedVehicleSegmentList);
				changedCustomerProfileDataITO.setEstimatedVehicleCount(estimatedVehicleCountITO);
				changedCustomerProfileDataITO.setChangeTimestamp(customerProfileDataOTO.getChangeTimestamp());

				customerFacade.modifyCustomerProfileData(changedCustomerProfileDataITO);

				return super.execute(aParam);
			}
		});

		ccwfb.addStep(new BCcCustomerContractModificationCommand() {

			@Override
			public void modifyCustomerContractBonusITO(
					BCigdCustomerContractBonusITO aCustomerContractBonusITO,
					BCiCustomerContractBonusOTO aCurrentData) {

				modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(2), null);
			}

			@Override
			public void modifyChangedCustomerContractITO(
					BCigdChangedCustomerContractITO aChangedCustomerContractITO,
					BCiCustomerContractDetailOTO aCurrentData) {

				aChangedCustomerContractITO.setContractState(BCnCustomerContractState.BACK_OFFICE_PROCESSING);
				aChangedCustomerContractITO.setResponsibleUserRole(BCnUserRole.BACK_OFFICE);
			}
		});

		ccwfb.addStep(new BCcCustomerContractModificationCommand() {

			@Override
			public void modifyCustomerContractBonusITO(
					BCigdCustomerContractBonusITO aCustomerContractBonusITO,
					BCiCustomerContractBonusOTO aCurrentData) {

				modifyBonusDefault(aCustomerContractBonusITO, BigDecimal.valueOf(4), null);
			}

			@Override
			public void modifyChangedCustomerContractITO(
					BCigdChangedCustomerContractITO aChangedCustomerContractITO,
					BCiCustomerContractDetailOTO aCurrentData) {

				aChangedCustomerContractITO.setContractState(BCnCustomerContractState.RELEASED);
				aChangedCustomerContractITO.setResponsibleUserRole(null);
			}
		});

		ccwfb.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				ccwfb.toWorkflowQueue(), null, null
		});

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider1", enabled = true)
	public void test1(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	private void modifyBonus(
			BCigdCustomerContractBonusITO aCustomerContractBonusITO,
			BCiCustomerContractBonusOTO aCurrentData,
			boolean aAdvertisingSubsidyModify) {

		List<BCiCustomerContractCarModelBonusOTO> carModelBonusList = aCurrentData.getCarModelBonusList();
		List<BCiCustomerContractCarModelBonusITO> changedList = new LinkedList<>();
		int i = 1;

		for (BCiCustomerContractCarModelBonusOTO contractCarModelBonusOTO : carModelBonusList) {

			BigDecimal discount = BigDecimal.valueOf(i + 4);
			BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
					contractCarModelBonusOTO.getCustomerContractConditionCarModelId(),
					discount);
			BigDecimal bonus = customerContractConditionBonusOTO.getBonus();
			BigDecimal volumeBonus = contractCarModelBonusOTO.getVolumeBonus();
			BigDecimal actionBonus = customerContractConditionBonusOTO.getActionBonus();

			BCigdCustomerContractCarModelBonusITO carModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			carModelBonusITO.setAdvertisingSubsidy(aAdvertisingSubsidyModify ? BigDecimal.valueOf(i++)
					: contractCarModelBonusOTO.getAdvertisingSubsidy());
			carModelBonusITO.setAdvertisingSubsidyMap(null);
			carModelBonusITO.setBonus(bonus);
			carModelBonusITO.setVolumeBonus(volumeBonus);
			carModelBonusITO.setActionBonus(actionBonus);
			carModelBonusITO.setBonusComment(contractCarModelBonusOTO.getBonusComment() + " BONUS!");
			carModelBonusITO.setCarCount(i);
			carModelBonusITO.setCustomCarModel(null);
			carModelBonusITO.setNewCustomCarModelIdent(null);
			carModelBonusITO.setCarModelComment(contractCarModelBonusOTO.getCarModelComment());
			carModelBonusITO.setCustomerContractConditionCarModelId(contractCarModelBonusOTO.getCustomerContractConditionCarModelId());
			carModelBonusITO.setDiscount(discount);
			carModelBonusITO.setActionCode(contractCarModelBonusOTO.getActionCode());

			changedList.add(carModelBonusITO);
		}

		aCustomerContractBonusITO.setCarModelBonusList(changedList);
	}

	private void modifyBonusDefault(
			BCigdCustomerContractBonusITO aCustomerContractBonusITO,
			BigDecimal aDiscountOffsetFromDefault,
			BigDecimal aBonusOffset) {

		BCiCustomerDAO customerDAO = BCsCustomerContractWorkflowHelper.getDaoManager().getCustomerDAO();

		List<BCiCustomerContractCarModelBonusITO> carModelBonusList = aCustomerContractBonusITO.getCarModelBonusList();
		List<BCiCustomerContractCarModelBonusITO> changedList = new LinkedList<>();

		for (BCiCustomerContractCarModelBonusITO contractCarModelBonusITO : carModelBonusList) {

			Integer carCount = contractCarModelBonusITO.getCarCount();
			BigDecimal discount = contractCarModelBonusITO.getDiscount();
			BigDecimal bonus = contractCarModelBonusITO.getBonus();
			BigDecimal actionBonus = contractCarModelBonusITO.getActionBonus();
			BigDecimal volumeBonus = contractCarModelBonusITO.getVolumeBonus();

			BCcCustomerContractConditionCarModelBonusEO defaultBonusEO = customerDAO.findCustomerContractConditionCarModelBonus(
					contractCarModelBonusITO.getCustomerContractConditionCarModelId(),
					null,
					true);

			if (defaultBonusEO != null) {
				discount = defaultBonusEO.getDependentValueFrom();
				if (aDiscountOffsetFromDefault != null) {
					discount = discount.add(aDiscountOffsetFromDefault);
					carCount = 1;
				}

				if (aBonusOffset != null) {
					bonus = defaultBonusEO.getBonus();
					bonus = bonus.add(aBonusOffset);
				}
				else {
					BCiCustomerContractConditionBonusOTO customerContractConditionBonusOTO = customerContractFacade.calculateCustomerContractBonus(
							contractCarModelBonusITO.getCustomerContractConditionCarModelId(),
							discount);

					bonus = customerContractConditionBonusOTO.getBonus();
				}

				actionBonus = defaultBonusEO.getActionBonus();
			}

			BCigdCustomerContractCarModelBonusITO changedContractCarModelBonusITO = new BCcgdCustomerContractCarModelBonusITO();
			changedContractCarModelBonusITO.setAdvertisingSubsidy(contractCarModelBonusITO.getAdvertisingSubsidy());
			changedContractCarModelBonusITO.setAdvertisingSubsidyMap(contractCarModelBonusITO.getAdvertisingSubsidyMap());
			changedContractCarModelBonusITO.setBonus(bonus);
			changedContractCarModelBonusITO.setVolumeBonus(volumeBonus);
			changedContractCarModelBonusITO.setActionBonus(actionBonus);
			changedContractCarModelBonusITO.setBonusComment(contractCarModelBonusITO.getBonusComment());
			changedContractCarModelBonusITO.setCarCount(carCount);
			changedContractCarModelBonusITO.setCustomCarModel(contractCarModelBonusITO.getCustomCarModel());
			changedContractCarModelBonusITO.setNewCustomCarModelIdent(contractCarModelBonusITO.getNewCustomCarModelIdent());
			changedContractCarModelBonusITO.setCarModelComment(contractCarModelBonusITO.getCarModelComment());
			changedContractCarModelBonusITO.setCustomerContractConditionCarModelId(contractCarModelBonusITO.getCustomerContractConditionCarModelId());
			changedContractCarModelBonusITO.setDiscount(discount);
			changedContractCarModelBonusITO.setActionCode(contractCarModelBonusITO.getActionCode());

			changedList.add(changedContractCarModelBonusITO);
		}

		aCustomerContractBonusITO.setCarModelBonusList(changedList);
	}

	private void modifyCustomerContractAdvertisingSubsidy(BCigdChangedCustomerContractITO aChangedCustomerContractITO) {

		List<BCiCustomerContractAdvertisingSubsidyITO> advertisingSubsidyList = new ArrayList<>();

		Map<String, BigDecimal> advertisingSubsidyMap = new HashMap<>();
		int applicationFrom = 10;
		for (int i = 0; i < 2; i++) {
			String advertisingSubsidyIdent = "step" + i;
			BigDecimal advertisingSubsidy = BigDecimal.valueOf((i + 1) * 100);

			advertisingSubsidyMap.put(advertisingSubsidyIdent, advertisingSubsidy);

			BCigdCustomerContractAdvertisingSubsidyITO advertisingSubsidyITO = new BCcgdCustomerContractAdvertisingSubsidyITO();
			advertisingSubsidyITO.setCustomerContractAdvertisingSubsidyId(null);
			advertisingSubsidyITO.setCustomerContractAdvertisingSubsidyIdent(advertisingSubsidyIdent);
			advertisingSubsidyITO.setApplicationFrom(applicationFrom);
			advertisingSubsidyITO.setApplicationTo(applicationFrom + 5);
			advertisingSubsidyITO.setAdvertisingSubsidy(advertisingSubsidy);

			advertisingSubsidyList.add(advertisingSubsidyITO);

			applicationFrom = applicationFrom + 5 + 1;
		}

		aChangedCustomerContractITO.setAdvertisingSubsidy(true);
		aChangedCustomerContractITO.setAdvertisingSubsidyAssignmentType(BCnCustomerContractAdvertisingSubsidyAssignmentType.APPLICATION_DEPENDENT_STEPS);
		aChangedCustomerContractITO.setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType.EURO);
		aChangedCustomerContractITO.setGlobalAdvertisingSubsidy(null);
		aChangedCustomerContractITO.setAdvertisingSubsidyList(advertisingSubsidyList);
		aChangedCustomerContractITO.setDealerNumberForCustomer("X1X2X3");

		List<BCiCustomerContractBonusITO> contractBonusList = aChangedCustomerContractITO.getContractBonusList();
		for (BCiCustomerContractBonusITO customerContractBonusITO : contractBonusList) {

			List<BCiCustomerContractCarModelBonusITO> carModelBonusList = customerContractBonusITO.getCarModelBonusList();
			for (BCiCustomerContractCarModelBonusITO customerContractCarModelBonusITO : carModelBonusList) {

				((BCigdCustomerContractCarModelBonusITO) customerContractCarModelBonusITO).setAdvertisingSubsidy(null);
				((BCigdCustomerContractCarModelBonusITO) customerContractCarModelBonusITO).setAdvertisingSubsidyMap(advertisingSubsidyMap);
			}
		}
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider2")
	public static Iterator<Object[]> provideData2() {

		List<Object[]> data = new LinkedList<>();

		BCiNLambdaFinalStateAutomaton<BCiWorkflowStep, BCnPeugeotWorkflowState> nlfsa = new BCcNLambdaFinalStateAutomaton<>(
				BCnPeugeotWorkflowState.class);
		nlfsa.addStartState(BCnPeugeotWorkflowState.START);

		for (int i = 0; i < 3; i++) {

			data.add(new Object[] {
					nlfsa, null, null
			});
		}
		return data.iterator();
	}

	/**
	 * @param aNlfsa ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider2", enabled = false)
	public void test2(
			BCiNLambdaFinalStateAutomaton<BCiWorkflowStep, BCnPeugeotWorkflowState> aNlfsa,
			Object aInitParam,
			Object aExpectedResult) throws Exception {

		Queue<BCiWorkflowStep> wf = aNlfsa.traverseRandom();
		Object result = BCsWorkflowProcessor.processWorkflow(wf, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}
}
