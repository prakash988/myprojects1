/**
 * PromoteAction Detail Tab Controller
 *
 * @author vivek.gn
 * @since 8/1/2019
 */
Ext.define('SDBP.view.planning.monetary.PromoteActionDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.sdbpPromoteActionDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel'
	],


	onRender: function () {
		this.getView().setLoading();
		// Make sure all the required formulae are evaluated first (this is necessary for the initial load)
		this.getViewModel().notify();
		this.onRefresh();
	},
	onRefresh: function () {

		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			params = {
				promoteActionId: vm.get('promoteActionId'),
				promoteActionVersionId: vm.get('promoteActionVersionId')
			},
			url = vm.isCreateMode() ? 'promoteAction/readPromoteActionDetailForNew.json' : 'promoteAction/readPromoteActionDetail.json';

		me.readDetailData(params, url);
	},

	readDetailData: function (params, url) {
		var me = this,
			v = me.getView(),
			vm = this.getViewModel();

		v.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: params
			})
			.then(function (result) {
				var data = result.data;
				if (result.success && data) {

					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('promoteActionRecord', data);
						if (!vm.isCreateMode()) {
							vm.set('promoteActionVersionId', data.selectedPromoteActionVersionId);
						}
						vm.set('promoteActionDeletionPermissionLevel', data.promoteActionDeletionPermissionLevel);
						vm.set('changeTimestamp', data.changeTimestamp);

						vm.getStore('promoteActionDetailHeaderGridStore').loadRawData(data.promoteActionVersionInfoList);
						vm.notify();
						v.refreshMode();
					});

				}
			})
			.always(v.setLoading.bind(v, false))
			.done();
	},

	onBaseDataRender: function (baseDataTab) {
		this.onNewSave = baseDataTab.fireEvent.bind(baseDataTab, 'save');
	},

	onNewSave: function () {
		// Hooked up in the base data sub-tab render listener
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {

		var v = this.getView(),
			vm = this.getViewModel();

		if (Ext.isObject(dataChangedArgs) && BC.utils.RecordUtils.recordState.INSERTED === dataChangedArgs.recordState) {
			vm.set('tabMode', BC.utils.BehaviorUtils.modes.view);
		}

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh();
	},

	onVersionInfoGridDblClick: function () {
		var me = this,
			vm = me.getViewModel(),
			slaveTabMode = vm.get('slaveTabPanelMode'),
			params = {
				promoteActionId: vm.get('promoteActionId'),
				promoteActionVersionId: vm.get('selectedRecord').getData().promoteActionVersionId
			};

		if (slaveTabMode === BC.utils.BehaviorUtils.modes.edit || slaveTabMode === BC.utils.BehaviorUtils.modes.create) {
			return;
		}
		me.readDetailData(params, 'promoteAction/readPromoteActionDetail.json');
	},

	onDelete: function () {
		var me = this,
			v = me.getView(),
			vm = this.getViewModel(),
			params = {
				promoteActionId: vm.get('promoteActionId'),
				changeTimestamp: vm.get('changeTimestamp')
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'promoteAction/deletePromoteAction.json',
						tContext: vm.get('tContext'),
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (v.hasListener('datachanged')) {
							var dataChangedArgs = {
								idName: SDBP.modelGen.planning.monetary.action.PromoteActionDetailOTOModel.metadata.promoteActionId.name,
								idValue: vm.get('promoteActionId'),
								recordState: BC.utils.RecordUtils.recordState.UPDATED
							};
							v.fireEvent('datachanged', dataChangedArgs);
						}
						if (result.success) {
							SDBP.MainTabPanel.remove(SDBP.MainTabPanel.getActiveTab())
						}
					})
					.always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onCreateCancel: function () {
		this.getView().destroy();
	},

	reloadVersionGrid: function (versionList) {
		this.getViewModel().getStore('promoteActionDetailHeaderGridStore').loadRawData(versionList);
	},

	/**
	 * @param {String} mode
	 * @param {BC.view.tab.TabPanel} slaveTab
	 * @param {String} oldMode
	 */
	onSlaveTabModeChanged: function (mode, slaveTab, oldMode) {
		var vm = this.getViewModel();
		vm.set('slaveTabPanelMode', mode);
	}
});