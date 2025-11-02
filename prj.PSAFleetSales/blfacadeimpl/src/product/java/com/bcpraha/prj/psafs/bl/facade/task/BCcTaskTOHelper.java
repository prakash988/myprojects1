package com.bcpraha.prj.psafs.bl.facade.task;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnTaskGridViewType;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.bl.common.to.task.BCiTaskItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCiUserSessionInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCiTaskStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.task.BCigdTaskStateOTO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskDocumentHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskEO;
import com.bcpraha.prj.psafs.dal.eo.task.BCcTaskHistoryEO;

/**
 * <p>
 * Title: {@link BCcTaskTOHelper}
 * </p>
 * <p>
 * Description: Task TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 7.2.2013 14:28:50
 */
@Service
public class BCcTaskTOHelper extends BCcCommonTOHelper {

	/**
	 * Fills {@link BCiTaskBrowseViewOTO}
	 *
	 * @param aTaskBrowseViewOTO TO to fill
	 * @param aTaskBrowseData List of task items
	 * @param aTaskCreationPermissionLevel Permission level for task creation
	 * @param aTaskListExportPermissionLevel Permission level for task list export
	 * @return Filled TO
	 */
	public BCigdTaskBrowseViewOTO fillTaskBrowseViewOTO(
			BCigdTaskBrowseViewOTO aTaskBrowseViewOTO,
			BCiBaseDataListOTO<BCiTaskItemOTO> aTaskBrowseData,
			BCnPermissionLevel aTaskCreationPermissionLevel,
			BCnPermissionLevel aTaskListExportPermissionLevel) {

		aTaskBrowseViewOTO.setTaskBrowseData(aTaskBrowseData);
		aTaskBrowseViewOTO.setTaskCreationPermissionLevel(aTaskCreationPermissionLevel);
		aTaskBrowseViewOTO.setTaskListExportPermissionLevel(aTaskListExportPermissionLevel);

		return aTaskBrowseViewOTO;
	}

	/**
	 * Fills {@link BCiTaskOverviewOTO}
	 *
	 * @param aTaskOverviewItemOTO TO to fill
	 * @param aTaskTrafficLight Task traffice light
	 * @param aTaskCount Number of tasks
	 * @param aTaskGridViewType Task grid view type
	 * @return Filled TO
	 */
	public BCigdTaskOverviewItemOTO fillTaskOverviewItemOTO(
			BCigdTaskOverviewItemOTO aTaskOverviewItemOTO,
			BCnTaskTrafficLight aTaskTrafficLight,
			Integer aTaskCount,
			BCnTaskGridViewType aTaskGridViewType) {

		aTaskOverviewItemOTO.setTaskTrafficLight(aTaskTrafficLight);
		aTaskOverviewItemOTO.setTaskCount(aTaskCount == null ? 0 : aTaskCount);
		aTaskOverviewItemOTO.setTaskGridViewType(aTaskGridViewType);

		return aTaskOverviewItemOTO;
	}

	/**
	 * Fills {@link BCiUserSessionInfoOTO}
	 *
	 * @param aTaskOverviewOTO TO to fill
	 * @param aTotalTasks Total tasks
	 * @param aGreenTasks Green tasks
	 * @param aYellowTasks Yellow tasks
	 * @param aRedTasks Red tasks
	 * @param aTaskOverviewForOtherUsersPermissionLevel Task overview for other users - permission
	 * 		level
	 * @return Filled TO
	 */
	public BCigdTaskOverviewOTO fillTaskOverviewOTO(
			BCigdTaskOverviewOTO aTaskOverviewOTO,
			BCiTaskOverviewItemOTO aTotalTasks,
			BCiTaskOverviewItemOTO aGreenTasks,
			BCiTaskOverviewItemOTO aYellowTasks,
			BCiTaskOverviewItemOTO aRedTasks,
			BCnPermissionLevel aTaskOverviewForOtherUsersPermissionLevel) {

		aTaskOverviewOTO.setTotalTasks(aTotalTasks);
		aTaskOverviewOTO.setGreenTasks(aGreenTasks);
		aTaskOverviewOTO.setYellowTasks(aYellowTasks);
		aTaskOverviewOTO.setRedTasks(aRedTasks);
		aTaskOverviewOTO.setTaskOverviewForOtherUsersPermissionLevel(aTaskOverviewForOtherUsersPermissionLevel);

		return aTaskOverviewOTO;
	}

	/**
	 * Fills {@link BCiTaskStateOTO}
	 *
	 * @param aTaskStateOTO TO to fill
	 * @param aTaskState Task state
	 * @param aPermissionLevel Permission level
	 * @return Filled TO
	 */
	public BCigdTaskStateOTO fillTaskStateOTO(BCigdTaskStateOTO aTaskStateOTO, BCnTaskState aTaskState, BCnPermissionLevel aPermissionLevel) {

		aTaskStateOTO.setState(aTaskState);
		aTaskStateOTO.setPermissionLevel(aPermissionLevel);

		return aTaskStateOTO;
	}

	/**
	 * Fills {@link BCiTaskInfoOTO}
	 *
	 * @param aTaskInfoOTO TO to fill
	 * @param aTaskEO Task data
	 * @return Filled TO
	 */
	public BCigdTaskInfoOTO fillTaskInfoOTO(BCigdTaskInfoOTO aTaskInfoOTO, BCcTaskEO aTaskEO) {

		BCcTaskHistoryEO lastTaskHistoryEO = aTaskEO.getLastTaskHistory();
		BCcDealerEO dealerEO = aTaskEO.getDealer();
		BCcTaskCategoryEO taskCategoryEO = aTaskEO.getTaskCategory();

		BCiKeyValueOTO<BCcDataId, String> dealerOTO;
		if (dealerEO == null) {
			dealerOTO = null;
		}
		else {
			dealerOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), dealerEO.getDealerId(), dealerEO.getDealerName());
		}

		BCiKeyValueOTO<BCcDataId, String> taskCategoryOTO = fillKeyValueOTO(
				new BCcgdKeyValueOTO<>(),
				taskCategoryEO.getTaskCategoryId(),
				taskCategoryEO.getTaskCategoryName());

		aTaskInfoOTO.setTaskId(aTaskEO.getTaskId());
		aTaskInfoOTO.setDealer(dealerOTO);
		aTaskInfoOTO.setTaskCategory(taskCategoryOTO);
		aTaskInfoOTO.setTaskCreatedAt(aTaskEO.getTaskCreatedAt());
		aTaskInfoOTO.setTaskCreatedByUserName(resolveDisplayName(aTaskEO.getTaskCreatedBy()));
		aTaskInfoOTO.setDescription(aTaskEO.getDescription());

		/* Last document */

		BCiKeyValueOTO<BCcDataId, String> taskDocumentDescriptorOTO = null;
		Collection<BCcTaskHistoryEO> taskHistoryCollection = aTaskEO.getTaskHistoryCollection();
		for (BCcTaskHistoryEO taskHistoryEO : taskHistoryCollection) {
			taskDocumentDescriptorOTO = createTaskDocumentDescriptor(taskHistoryEO.getTaskDocumentHistoryCollection());
			if (taskDocumentDescriptorOTO != null) {
				break;
			}
		}

		/* Last modified values */

		BCcUserEO responsibleUserEO = lastTaskHistoryEO.getResponsibleUser();
		BCiKeyValueOTO<BCcDataId, String> responsibleUserOTO = createUserOTO(responsibleUserEO);

		aTaskInfoOTO.setDeadline(lastTaskHistoryEO.getDeadline());
		aTaskInfoOTO.setState(lastTaskHistoryEO.getState());
		aTaskInfoOTO.setStateChangedAt(lastTaskHistoryEO.getStateChangedAt());
		aTaskInfoOTO.setStateChangedByUserName(resolveDisplayName(lastTaskHistoryEO.getStateChangedBy()));
		aTaskInfoOTO.setResponsibleUser(responsibleUserOTO);
		aTaskInfoOTO.setComment(lastTaskHistoryEO.getComment());
		aTaskInfoOTO.setDocument(taskDocumentDescriptorOTO);

		aTaskInfoOTO.setTrafficLight(lastTaskHistoryEO.getTaskTrafficLight());

		return aTaskInfoOTO;
	}

	/**
	 * Fills {@link BCiTaskInfoOTO}
	 *
	 * @param aTaskInfoOTO TO to fill
	 * @param aDealerEO Preselected dealer
	 * @param aUserEO Current user
	 * @param aState Task state
	 * @return Filled TO
	 */
	public BCigdTaskInfoOTO fillTaskInfoOTOForNewTask(
			BCigdTaskInfoOTO aTaskInfoOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aUserEO,
			BCnTaskState aState) {

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCiKeyValueOTO<BCcDataId, String> dealerOTO;
		if (aDealerEO == null) {
			dealerOTO = null;
		}
		else {
			dealerOTO = fillKeyValueOTO(new BCcgdKeyValueOTO<>(), aDealerEO.getDealerId(), aDealerEO.getDealerName());
		}

		aTaskInfoOTO.setTaskId(null);
		aTaskInfoOTO.setDealer(dealerOTO);
		aTaskInfoOTO.setTaskCategory(null);
		aTaskInfoOTO.setTaskCreatedAt(currentDate);
		aTaskInfoOTO.setTaskCreatedByUserName(resolveDisplayName(aUserEO));
		aTaskInfoOTO.setDescription(null);

		/* Last modified values */

		BCiKeyValueOTO<BCcDataId, String> responsibleUserOTO = createUserOTO(aUserEO);

		aTaskInfoOTO.setDeadline(null);
		aTaskInfoOTO.setState(aState);
		aTaskInfoOTO.setStateChangedAt(currentDate);
		aTaskInfoOTO.setStateChangedByUserName(resolveDisplayName(aUserEO));
		aTaskInfoOTO.setResponsibleUser(responsibleUserOTO);
		aTaskInfoOTO.setComment(null);
		aTaskInfoOTO.setDocument(null);

		aTaskInfoOTO.setTrafficLight(BCnTaskTrafficLight.GREEN);

		return aTaskInfoOTO;
	}

	/**
	 * Fills {@link BCiTaskHistoryItemOTO}
	 *
	 * @param aTaskHistoryItemOTO TO to fill
	 * @param aLastTaskHistoryEO Last tak history data
	 * @return Filled TO
	 */
	public BCigdTaskHistoryItemOTO fillTaskHistoryItemOTO(BCigdTaskHistoryItemOTO aTaskHistoryItemOTO, BCcTaskHistoryEO aLastTaskHistoryEO) {

		BCiKeyValueOTO<BCcDataId, String> taskDocumentDescriptorOTO = createTaskDocumentDescriptor(aLastTaskHistoryEO.getTaskDocumentHistoryCollection());

		aTaskHistoryItemOTO.setDeadline(aLastTaskHistoryEO.getDeadline());
		aTaskHistoryItemOTO.setState(aLastTaskHistoryEO.getState());
		aTaskHistoryItemOTO.setStateChangedAt(aLastTaskHistoryEO.getStateChangedAt());
		aTaskHistoryItemOTO.setStateChangedByUserName(resolveDisplayName(aLastTaskHistoryEO.getStateChangedBy()));
		aTaskHistoryItemOTO.setResponsibleUserName(resolveDisplayName(aLastTaskHistoryEO.getResponsibleUser()));
		aTaskHistoryItemOTO.setComment(aLastTaskHistoryEO.getComment());
		aTaskHistoryItemOTO.setDocument(taskDocumentDescriptorOTO);

		return aTaskHistoryItemOTO;
	}

	/**
	 * Fills {@link BCiTaskDetailOTO}
	 *
	 * @param aTaskDetailOTO TO to fill
	 * @param aTaskEO Task data
	 * @param aTaskHistoryList List containing all historical changes
	 * @param aTaskModificationPermissionLevel Permission level for task modification
	 * @param aTaskDeletionPermissionLevel Permission level for task deletion
	 * @param aDealerModificationPermissionLevel Permission level for dealer modification
	 * @param aTaskCategoryModificationPermissionLevel Permission level for task category value
	 * 		modification
	 * @param aDeadlineModificationPermissionLevel Permission level for deadline value modification
	 * @param aDescriptionModificationPermissionLevel Permission level for description value
	 * 		modification
	 * @param aAvailableStates Array of available state for state value modification
	 * @param aStateForModification Predefined state value for modification
	 * @param aMinimalDeadline Minimal deadline
	 * @return Filled TO
	 */
	public BCigdTaskDetailOTO fillTaskDetailOTO(
			BCigdTaskDetailOTO aTaskDetailOTO,
			BCcTaskEO aTaskEO,
			List<BCiTaskHistoryItemOTO> aTaskHistoryList,
			BCnPermissionLevel aTaskModificationPermissionLevel,
			BCnPermissionLevel aTaskDeletionPermissionLevel,
			BCnPermissionLevel aDealerModificationPermissionLevel,
			BCnPermissionLevel aTaskCategoryModificationPermissionLevel,
			BCnPermissionLevel aDeadlineModificationPermissionLevel,
			BCnPermissionLevel aDescriptionModificationPermissionLevel,
			BCiTaskStateOTO[] aAvailableStates,
			BCnTaskState aStateForModification,
			Date aMinimalDeadline) {

		fillTaskInfoOTO(aTaskDetailOTO, aTaskEO);

		aTaskDetailOTO.setTaskHistoryList(aTaskHistoryList);

		/* Action permissions */
		aTaskDetailOTO.setTaskModificationPermissionLevel(aTaskModificationPermissionLevel);
		aTaskDetailOTO.setTaskDeletionPermissionLevel(aTaskDeletionPermissionLevel);

		/* Field modification permissions */
		aTaskDetailOTO.setDealerModificationPermissionLevel(aDealerModificationPermissionLevel);
		aTaskDetailOTO.setTaskCategoryModificationPermissionLevel(aTaskCategoryModificationPermissionLevel);
		aTaskDetailOTO.setDeadlineModificationPermissionLevel(aDeadlineModificationPermissionLevel);
		aTaskDetailOTO.setDescriptionModificationPermissionLevel(aDescriptionModificationPermissionLevel);
		aTaskDetailOTO.setAvailableStates(aAvailableStates);
		aTaskDetailOTO.setStateForModification(aStateForModification);
		aTaskDetailOTO.setMinimalDeadline(aMinimalDeadline);

		aTaskDetailOTO.setChangeTimestamp(aTaskEO.getChangeTimestamp());

		return aTaskDetailOTO;
	}

	/**
	 * Fills {@link BCiTaskDetailOTO}
	 *
	 * @param aTaskDetailOTO TO to fill
	 * @param aDealerEO Preselected delaer
	 * @param aUserEO Current user
	 * @param aState Task state
	 * @param aTaskModificationPermissionLevel Permission level for task modification
	 * @param aTaskDeletionPermissionLevel Permission level for task deletion
	 * @param aDealerModificationPermissionLevel Permission level for dealer modification
	 * @param aTaskCategoryModificationPermissionLevel Permission level for task category value
	 * 		modification
	 * @param aDeadlineModificationPermissionLevel Permission level for deadline value modification
	 * @param aDescriptionModificationPermissionLevel Permission level for description value
	 * 		modification
	 * @param aAvailableStates Array of available state for state value modification
	 * @param aMinimalDeadline Minimal deadline
	 * @return Filled TO
	 */
	public BCigdTaskDetailOTO fillTaskDetailOTOForNewTask(
			BCigdTaskDetailOTO aTaskDetailOTO,
			BCcDealerEO aDealerEO,
			BCcUserEO aUserEO,
			BCnTaskState aState,
			BCnPermissionLevel aTaskModificationPermissionLevel,
			BCnPermissionLevel aTaskDeletionPermissionLevel,
			BCnPermissionLevel aDealerModificationPermissionLevel,
			BCnPermissionLevel aTaskCategoryModificationPermissionLevel,
			BCnPermissionLevel aDeadlineModificationPermissionLevel,
			BCnPermissionLevel aDescriptionModificationPermissionLevel,
			BCiTaskStateOTO[] aAvailableStates,
			Date aMinimalDeadline) {

		fillTaskInfoOTOForNewTask(aTaskDetailOTO, aDealerEO, aUserEO, aState);

		List<BCiTaskHistoryItemOTO> taskHistoryList = Collections.emptyList();

		aTaskDetailOTO.setTaskHistoryList(taskHistoryList);

		/* Action permissions */
		aTaskDetailOTO.setTaskModificationPermissionLevel(aTaskModificationPermissionLevel);
		aTaskDetailOTO.setTaskDeletionPermissionLevel(aTaskDeletionPermissionLevel);

		/* Field modification permissions */
		aTaskDetailOTO.setDealerModificationPermissionLevel(aDealerModificationPermissionLevel);
		aTaskDetailOTO.setTaskCategoryModificationPermissionLevel(aTaskCategoryModificationPermissionLevel);
		aTaskDetailOTO.setDeadlineModificationPermissionLevel(aDeadlineModificationPermissionLevel);
		aTaskDetailOTO.setDescriptionModificationPermissionLevel(aDescriptionModificationPermissionLevel);
		aTaskDetailOTO.setAvailableStates(aAvailableStates);
		aTaskDetailOTO.setStateForModification(aState);
		aTaskDetailOTO.setMinimalDeadline(aMinimalDeadline);

		aTaskDetailOTO.setChangeTimestamp(null);

		return aTaskDetailOTO;
	}

	/**
	 * Creates list of task document descriptors
	 *
	 * @param aTaskDocumentHistoryCollection List of task documents in EOs
	 * @return list of task document descriptors
	 */
	private BCiKeyValueOTO<BCcDataId, String> createTaskDocumentDescriptor(
			Collection<BCcTaskDocumentHistoryEO> aTaskDocumentHistoryCollection) {

		if (aTaskDocumentHistoryCollection.size() > 1) {
			throw new IllegalStateException("Only one document can be assigned to a task history!");
		}

		BCiKeyValueOTO<BCcDataId, String> documentDescriptionOTO = aTaskDocumentHistoryCollection.stream()
				.map(e -> createDocumentDescriptionOTO(e.getDocument(), false))
				.findFirst()
				.orElse(null);

		return documentDescriptionOTO;
	}

}
