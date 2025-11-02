/**
 * promote action plan data sub tab controller
 *
 * @author priyanka.khatawate
 * @since 30-03-2020
 */
Ext.define('SDBP.view.planning.monetary.plan.PromoteActionPlanDataSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionPlanDataSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'BC.utils.ResourceUtils',
		'SDBP.i18n',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel',
		'SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataITOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = { promoteActionVersionId: vm.getParent().get('promoteActionVersionId') },
			url = 'promoteAction/readPromoteActionPlanData.json',
			currentMode = vm.get('slaveTabMode');

		v.setLoading(true);
		vm.set('isBudgetFileUploadFieldChanged', false);
		vm.set('isTocFileUploadFieldChanged', false);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/** @type {SDBP.planning.monetary.action.plan.PromoteActionPlanDataOTO} */
				var data = result.data;
				if (result.success && data) {
					vm.set('promoteActionPlanDataRecord', data);
					vm.set('promoteActionVersionId', data.promoteActionVersionId);
					vm.set('originalSimplePlanBudget', data.simplePlanBudget);
					vm.set('originalSimplePlanVolumeValue', data.simplePlanVolumeValue);
					(data.budgetSectionState) ? vm.set('originalBudgetSectionState', data.budgetSectionState.id) : vm.set('originalBudgetSectionState', data.budgetSectionState);
					(data.tocSectionState) ? vm.set('originalTocSectionState', data.tocSectionState.id) : vm.set('originalTocSectionState', data.tocSectionState)
					vm.getStore('budgetSectionStateComboStore').loadRawData(data.availableBudgetSectionStateList);
					vm.getStore('tocSectionStateComboStore').loadRawData(data.availableTocSectionStateList);

					vm.notify();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	doModifyPromoteActionApprovalState: function (promoteActionSectionApprovalId, promoteActionApprovalState, changeTimestamp) {
		var me = this,
			params = {
				promoteActionSectionApprovalId: promoteActionSectionApprovalId,
				promoteActionApprovalState: promoteActionApprovalState,
				changeTimestamp: changeTimestamp
			};

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/modifyPromoteActionApprovalState.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onRefresh();
				}
			})

	},

	onBudgetDocumentChange: function () {
		this.getViewModel().set('isBudgetFileUploadFieldChanged', true);
	},

	onTocDocumentChange: function () {
		this.getViewModel().set('isTocFileUploadFieldChanged', true);
	},

	onEdit: function () {
		this.getViewModel().set('slaveTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		var me = this,
			vm = this.getViewModel(),
			form = this.getView().down('bcFormPanel');
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT, function (choice) {
			if (choice === 'yes') {
				form.reset();
				vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
				me.onRefresh();
			}
		});
	},

	onPromoteActionBudgetPlanTemplateExport: function () {
		var vm = this.getViewModel(),
			params = { promoteActionVersionId: vm.get('promoteActionVersionId') };

		BC.utils.ResourceUtils.generateAndDownloadDocument(
			{
				tContext: vm.get('tContext'),
				requestConfig: {
					url: 'promoteAction/readPromoteActionBudgetPlanTemplateExport.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				}
			},
			true
		);
	},

	onSave: function () {
		const view = this.getView();
		if (view.down('bcFormPanel').isValid()) {
			view.setLoading(true);
			this.saveData(false);
		}
	},

	/**
	 * @returns {SDBP.planning.monetary.action.PromoteActionPlanDataITO}
	 */
	changedPlanDataITO: function (approvalsEnabledValue) {
		var vm = this.getViewModel(),
			r = this.getViewModel().get('promoteActionPlanDataRecord');
		r.promoteActionVersionId = vm.get('promoteActionVersionId');
		r.resetOfAllPromoteActionApprovalsEnabled = approvalsEnabledValue;
		r = BC.utils.RecordUtils.getByTOMetadata(r, SDBP.modelGen.planning.monetary.action.plan.PromoteActionPlanDataITOModel.metadata);
		return r;
	},

	saveData: function (approvalsEnabledValue) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			form = this.getView().down('bcFormPanel');

		BC.utils.RequestUtils
			.ajax({
				url: 'promoteAction/modifyPromoteActionPlanData.json',
				params: this.changedPlanDataITO(approvalsEnabledValue)
			})
			.then(function (result) {
				if (result.success) {
					var data = result.data;
					if (data.resetOfAllPromoteActionApprovalsRequired === true) {
						Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, SDBP.i18n.text.MOCHTEN_SIE_WIRKLICH_IN_DEN_STATUS__IN_BEARBEITUNG__ZURUCKKEHREN__DIES_WIRD_ALLE_BESTEHENDEN_FREIGABEN_ZURUCKSETZEN, function (choice) {
							if (choice === 'yes') {
								me.saveData(true);
							} else {
								v.setLoading(false);
							}
						});
					} else {

						form.reset();
						vm.set('slaveTabMode', BC.utils.BehaviorUtils.modes.view);
						if (v.hasListener('datachanged')) {
							var dataChangedArgs = {
								idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
								idValue: vm.get('promoteActionId'),
								recordState: BC.utils.RecordUtils.recordState.INSERTED
							};
							v.fireEvent('datachanged', dataChangedArgs);  // to refresh browse tab
						}
						else {
							me.onRefresh();
						}
					}
				} else {
					v.setLoading(false);
				}
			}, function () {
				v.setLoading(false);
			})
			.done();
	},

	onDocumentClick: function (value) {
		BC.utils.ResourceUtils.downloadDocument("system/readDocument.downmedia",
			{ "docId": value.id },
			true,
			null
		);
	}
});
