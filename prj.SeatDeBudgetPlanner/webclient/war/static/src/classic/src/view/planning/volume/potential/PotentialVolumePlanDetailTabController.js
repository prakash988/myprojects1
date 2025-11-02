/**
 * Potential Volume Plan Detail Tab Controller
 *
 * @author solan
 * @since 12-Oct-21
 */
Ext.define('SDBP.view.planning.volume.potential.PotentialVolumePlanDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPotentialVolumeDetailTabController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.RequestUtils',
		'SDBP.EnumMetadata',
		'SDBP.i18n',
		'SDBP.view.planning.volume.potential.section.PotentialVolumePlanSectionSubTab'
	],

	uses: [
		'BC.utils.TaskUtils',
		'SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel'
	],

	onRender: function () {
		this.getView().setLoading(true);
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},

	onRefresh: function () {
		this.readDetailData();
	},

	readDetailData: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId'),
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/readPlanDetail.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanDetailOTOModel} */
				const data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('potentialVolumePlanRecord', data);
						vm.notify();
					});
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},
	/**
	 * @private
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionViewDescriptorOTO[]} potentialVolumePlanningSectionList
	 * @param {String} sectionViewIdent
	 * @returns {boolean}
	 */
	potentialVolumePlanningSectionListContains: function (potentialVolumePlanningSectionList, sectionViewIdent) {
		let r = false;
		for (let i = 0; i < potentialVolumePlanningSectionList.length; i++) {
			if (potentialVolumePlanningSectionList[i].viewIdent === sectionViewIdent) {
				r = true;
				break;
			}
		}
		return r;
	},

	/** @param {SDBP.planning.volume.potential.PotentialVolumePlanningSectionViewDescriptorOTO} potentialVolumePlanningSection */
	prepareSubTabItemForManage: function (potentialVolumePlanningSection) {
		const isNew = potentialVolumePlanningSection.potentialBasedVolumePlanningSectionId == null;
		return {
			xtype: 'sdbpPotentialVolumePlanSectionSubTab',
			tabPermissionName: potentialVolumePlanningSection.viewIdent,
			potentialVolumePlanningSectionSubTab: true,  //flag that identifies the tab as "dynamic protocol request subTab
			title: potentialVolumePlanningSection.title,
			viewModel: {
				data: {
					potentialVolumePlanningSectionId: isNew ? null : potentialVolumePlanningSection.potentialBasedVolumePlanningSectionId,
					slaveTabMode: isNew ? BC.utils.BehaviorUtils.modes.create : BC.utils.BehaviorUtils.modes.view,
					slaveTabTitle: isNew ? null : potentialVolumePlanningSection.title,
				}
			},
			listeners: {
				datachanged: 'onSectionSubTabDataChanged',
				createSectionTab: 'onCreateSectionTab',
				calculateSubTab: 'onCalculateSubTab'
			}
		};
	},

	/**
	 * @param {BC.view.tab.SlaveTabPanel} subTabPanel
	 */
	onSubTabReconfigure: function (subTabPanel) {
		const me = this,
			vm = this.getViewModel();

		/** @type{SDBP.planning.volume.potential.PotentialVolumePlanDetailOTO} data */
		const protocolDetail = vm.get('potentialVolumePlanRecord');
		/** @type{SDBP.planning.volume.potential.PotentialVolumePlanningSectionViewDescriptorOTO[]} data */
		const potentialVolumePlanningSectionList = protocolDetail.potentialVolumePlanningSectionList;

		if (!Ext.isEmpty(potentialVolumePlanningSectionList)) {
			const potentialVolumePlanningSectionId = vm.get('potentialVolumePlanningSectionId');
			subTabPanel.items.each(function (tab) {
				if (tab.potentialVolumePlanningSectionSubTab && !me.potentialVolumePlanningSectionListContains(potentialVolumePlanningSectionList, tab.tabPermissionName)) {
					subTabPanel.remove(tab);
				}
			});
			for (let i = 0; i < potentialVolumePlanningSectionList.length; i++) {
				subTabPanel.manageTab(
					me.prepareSubTabItemForManage(
						potentialVolumePlanningSectionList[i],
					),
					BC.EnumMetadata.permissionLevel.constants.ENABLED.name);

				if (potentialVolumePlanningSectionId && potentialVolumePlanningSectionId === potentialVolumePlanningSectionList[i].potentialBasedVolumePlanningSectionId) {
					subTabPanel.setDefaultActiveTab({
						tabPermissionName: potentialVolumePlanningSectionList[i].viewIdent,
					});
				}
			}
		} else {
			subTabPanel.items.each(function (tab) {
				if (tab.potentialVolumePlanningSectionSubTab) {
					subTabPanel.remove(tab);
				}
			});
			if (!Ext.isEmpty(subTabPanel.getDefaultActiveTab()) && subTabPanel.getDefaultActiveTab().tabPermissionName) {
				subTabPanel.setActiveTab(subTabPanel.getSlaveTab(subTabPanel.getDefaultActiveTab().tabPermissionName));
			}
		}
		vm.set('potentialVolumePlanningSectionId', null);
	},

	updateSectionList: function (dataChangedArgs) {
		const vm = this.getViewModel();
		let newPlanningSectionList;
		const planningSectionList = vm.get('potentialVolumePlanRecord.potentialVolumePlanningSectionList');
		if (BC.utils.RecordUtils.recordState.INSERTED === dataChangedArgs.recordState ||
			BC.utils.RecordUtils.recordState.UPDATED === dataChangedArgs.recordState) {
			if (BC.utils.RecordUtils.recordState.INSERTED === dataChangedArgs.recordState) {
				newPlanningSectionList = planningSectionList.concat(dataChangedArgs.descriptor);
			} else {
				if (!Ext.isEmpty(planningSectionList)) {
					newPlanningSectionList = [];
					for (let i = 0; i < planningSectionList.length; i++) {
						if (planningSectionList[i].potentialBasedVolumePlanningSectionId === dataChangedArgs.idValue) {
							newPlanningSectionList.push(dataChangedArgs.descriptor);
						} else {
							newPlanningSectionList.push(planningSectionList[i]);
						}
					}
				}
			}
			vm.set('defaultActiveTab', {
				tabPermissionName: dataChangedArgs.descriptor.viewIdent,
				viewModel: {
					data: {
						potentialVolumePlanningSectionId: dataChangedArgs.descriptor.potentialBasedVolumePlanningSectionId,
						slaveTabMode: BC.utils.BehaviorUtils.modes.view,
						slaveTabTitle: dataChangedArgs.descriptor.title
					}
				}
			});
			vm.set('potentialVolumePlanningSectionId', dataChangedArgs.descriptor.potentialBasedVolumePlanningSectionId);
		} else if (BC.utils.RecordUtils.recordState.DELETED === dataChangedArgs.recordState) {
			if (!Ext.isEmpty(planningSectionList)) {
				newPlanningSectionList = [];
				for (let i = 0; i < planningSectionList.length; i++) {
					if (planningSectionList[i].potentialBasedVolumePlanningSectionId !== dataChangedArgs.idValue) {
						newPlanningSectionList.push(planningSectionList[i]);
					}
				}
			}
			// set default tab to TotalTab
			this.getViewModel().set('defaultActiveTab', {
				tabPermissionName: SDBP.modelGen.planning.volume.potential.PotentialVolumePlanDetailOTOModel.metadata.viewPotentialBasedVolumePlanTotalDataPermissionLevel.name
			});
			vm.set('isInit', true);
		}
		vm.set('potentialVolumePlanRecord.potentialVolumePlanningSectionList', newPlanningSectionList);
		vm.notify();
	},

	/**
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {
		const v = this.getView();

		if (Ext.isObject(dataChangedArgs)) {
			this.updateSectionList(dataChangedArgs);
		}

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh();
	},

	/**
	 * After a change request has been processed (approved/rejected)
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSectionSubTabDataChanged: function (dataChangedArgs) {
		this.onSlaveTabDataChanged(dataChangedArgs);
	},

	onCreateSectionTab: function () {
		const me = this;
		const v = this.getView();
		const vm = this.getViewModel();
		const subTabPanel = v.lookupReference('potentialVolumePlanDetailSubTabPanel');
		const newTabPermissionName = "potentialVolumePlanningSection" + "New";
		subTabPanel.manageTab(
			me.prepareSubTabItemForManage({
				viewIdent: newTabPermissionName,
				title: SDBP.i18n.text.view.planning.volume.potential.section.TITLE,
			}),
			BC.EnumMetadata.permissionLevel.constants.ENABLED.name);

		vm.set('defaultActiveTab', {
			tabPermissionName: newTabPermissionName
		})
		vm.notify();
		if (!Ext.isEmpty(subTabPanel.getDefaultActiveTab()) && subTabPanel.getDefaultActiveTab().tabPermissionName) {
			subTabPanel.setActiveTab(subTabPanel.getSlaveTab(subTabPanel.getDefaultActiveTab().tabPermissionName));
		}
	},

	onCalculateSubTab: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			me = this,
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId'),
			};

		v.setLoading(true);

		BC.utils.TaskUtils.runAsyncTaskProcess({
			renderTo: v.getEl(),
			requestConfig: {
				params: params,
				url: 'potentialVolume/calculatePotentialVolumePlanData.json',
			},
			tContext: vm.get('tContext'),
			refreshType: 'wait',
			finishCallbackFn: function (result, success) {

				if (success) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						v.setLoading(false);
						vm.notify();
						me.onRefresh();
					});
				} else {
					v.setLoading(false);
				}
			}
		});

	},

	/**
	 *
	 * @param {String} carFilterType
	 * @param {any} value
	 * @param {String|Array|null} potentialVolumePlanningSectionIds
	 * @param  {String|null} carBrand
	 * @param {String|null} carModelId
	 * @returns {String}
	 */
		generateCarBrowseTabLink: function (carFilterType, value, potentialVolumePlanningSectionIds = null, carBrand = null, carModelId = null) {
		const me = this;
		return BC.utils.LinkUtils.generateLink(value, function () {
			SDBP.MainTabPanel.openCarBrowseTab(carFilterType, me.getViewModel().get('potentialVolumePlanId'), potentialVolumePlanningSectionIds, carBrand, carModelId);
		});
	},

	/**
	 * Prepares view model data for VolumePlanValidationResultDialog
	 * @param {SDBP.planning.volume.potential.PotentialVolumePlanValidationResultOTO} data
	 * @param {boolean} validationStatusChange
	 * @param {boolean} isFreeze
	 */
	prepareVolumePlanValidationResultDialog: function (data, validationStatusChange = false, isFreeze = false) {
		const me = this,
			vm = me.getViewModel();
		let validationStatusChangeText = null;

		const validationCarsText = SDBP.i18n.text.view.planning.volume.potential.ValidationResultDialog.BERUCKSICHTIGTFAHRZEUGE;
		const validationOverlappingCarsText = me.generateCarBrowseTabLink(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_OVERLAPPING_CARS.name, data.overlappingCarCount) + ' ' +
			validationCarsText;
		const validationNotFittingText = SDBP.i18n.text.view.planning.volume.potential.ValidationResultDialog.BERUCKSICHTIGTFAHRZEUGE1;
		const validationNotFittingCarsText = me.generateCarBrowseTabLink(SDBP.EnumMetadata.car.CarFilterType.constants.POTENTIAL_VOLUME_PLAN_NOT_FITTING_CARS.name, data.missingCarCount) + ' ' +
			validationNotFittingText;

		if (validationStatusChange) {
			if (isFreeze) {
				// freeze text
				validationStatusChangeText = SDBP.i18n.text.view.planning.volume.potential.ValidationResultDialog.statusChange.FREEZE
			} else {
				// publish text
				validationStatusChangeText = SDBP.i18n.text.view.planning.volume.potential.ValidationResultDialog.statusChange.PUBLISH
			}
			validationStatusChangeText += '<br>' + SDBP.i18n.text.view.planning.volume.potential.ValidationResultDialog.statusChange.SECONDSENTENCE
		}

		vm.set('validationOverlappingCarsText', validationOverlappingCarsText);
		vm.set('validationNotFittingCarsText', validationNotFittingCarsText);
		vm.set('validationStatusChangeText', validationStatusChangeText);
		vm.set('validationStatusChange', validationStatusChange);
	},

	onPotentialVolumePlanValidationResultDialogOk: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView();

		v.getPotentialVolumePlanValidationResultDialog().hide();

		const validationLastAction = vm.get('validationLastAction');
		if (validationLastAction === 'freeze') {
			me.onFreeze(true)
		} else if (validationLastAction === 'publish') {
			me.onPublish(true)
		}
	},

	onValidate: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId')
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/validatePotentialVolumePlan.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanValidationResultOTO} data */
				const data = result.data;
				if (result.success && data) {
					me.prepareVolumePlanValidationResultDialog(data);

					v.getPotentialVolumePlanValidationResultDialog().show();
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onFreezeHandler: function () {
		this.onFreeze();
	},

	onFreeze: function (forceUpdate = false) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId'),
				forceUpdate
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/freezePotentialVolumePlan.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanValidationResultOTO} data */
				const data = result.data;
				if (result.success && data) {
					if (data.valid) {
						me.onRefresh();
					} else {
						vm.set('validationLastAction', 'freeze');
						me.prepareVolumePlanValidationResultDialog(data, true, true);

						v.getPotentialVolumePlanValidationResultDialog().show();
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onExport: function () {
		const vm = this.getViewModel(),
			potentialVolumePlanId = vm.get('potentialVolumePlanId');

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'potentialVolume/exportPotentialVolumePlan.json',
					params: {
						potentialVolumePlanId: potentialVolumePlanId
					}
				}
			},
			true
		);
	},

	onPublishHandler: function () {
		this.onPublish();
	},

	onPublish: function (forceUpdate = false) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				potentialVolumePlanId: vm.get('potentialVolumePlanId'),
				forceUpdate
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'potentialVolume/publishPotentialVolumePlan.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type {SDBP.planning.volume.potential.PotentialVolumePlanValidationResultOTO} data */
				const data = result.data;
				if (result.success && data) {
					if (data.valid) {
						me.onRefresh();
					} else {
						vm.set('validationLastAction', 'publish');
						me.prepareVolumePlanValidationResultDialog(data, true, false);

						v.getPotentialVolumePlanValidationResultDialog().show();
					}
				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

});