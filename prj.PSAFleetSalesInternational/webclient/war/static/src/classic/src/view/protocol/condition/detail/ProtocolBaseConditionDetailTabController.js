/**
 * Protocol Base Condition Detail Tab Controller
 *
 * @author bretislav.kindl
 * @since 14.04.2022
 */
Ext.define('PSAFS.view.protocol.condition.detail.ProtocolBaseConditionDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolBaseConditionDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.ResourceUtils',
		'PSAFS.view.protocol.condition.detail.dialog.ProtocolBaseConditionSplitFormDialog',
		'PSAFS.view.protocol.condition.detail.dialog.stateDialog.BaseConditionStateModificationDialog'
	],

	onRender: function () {
		const me = this,
			vm = me.getViewModel();

		// Make sure all the required formulae are evaluated first
		vm.notify();
		me.onRefresh();
	},

	onRefresh: function () {
		const v = this.getView();

		v.setLoading(true);

		const me = this,
			vm = this.getViewModel(),
			url = (vm.get('baseConditionTabMode') === BC.utils.BehaviorUtils.modes.create)
				? 'protocolBaseCondition/readProtocolBaseConditionDetailForNew.json'
				: 'protocolBaseCondition/readProtocolBaseConditionDetail.json';
		let params = { protocolBaseConditionId: vm.get('protocolBaseConditionId') };

		if (vm.get('baseConditionTabMode') === BC.utils.BehaviorUtils.modes.create) {
			params.protocolBaseConditionSplitType = vm.get('splitBaseCondition.id');
		}

		this.refreshPending = true;
		BC.utils.RequestUtils.ajax({
			url: url,
			params: BC.utils.RequestUtils.encodeRequestParams(params)
		})
			.then(function (result) {
				/** @param {PSAFS.protocol.condition.ProtocolBaseConditionDetailOTO} data */
				const data = result.data;

				if (result.success) {
					vm.set('protocolBaseConditionDetailData', data);
					vm.set('protocolBaseConditionDeletionPermissionLevel', data.protocolBaseConditionDeletionPermissionLevel);
					vm.set('protocolBaseConditionDataUploadPermissionLevel', data.protocolBaseConditionDataUploadPermissionLevel);
					vm.set('protocolBaseConditionTemplateGenerationPermissionLevel', data.protocolBaseConditionTemplateGenerationPermissionLevel);
				}
			})
			.always(function () {
				me.refreshPending = false;
				v.setLoading(false);
			})
			.done();
	},

	onBaseConditionHistory: function () {
		let me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			conditionGridStore = vm.getStore('baseConditionHistoryGridStore');

		v.getBaseConditionHistoryDialog().show();

		conditionGridStore.load();
	},

	onBaseModelHistoryDialogClose: function () {
		this.getView().getBaseConditionHistoryDialog().hide();
	},

	onSplitBaseConditionDialogClose: function (btn) {
		let me = this,
			dlg = btn.up('bcFormDialogWindow');
		dlg.hide();
		dlg.destroy();
	},

	onSplitBaseConditionDialogOk: function (btn) {
		const me = this,
			vm = me.getViewModel();
		me.onSplitBaseConditionDialogClose(btn);
		vm.set('baseConditionTabMode', BC.utils.BehaviorUtils.modes.create);
		me.lookupReference('protocolBaseConditionDetailSlaveTabPanel').setActiveTab(0);
		me.onRefresh();
	},

	onSplitBtnClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		let dlg = v.add({ xtype: 'psafsProtocolBaseConditionSplitFormDialog' });
		dlg.show();
	},

	onDeleteBtnClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			protocolBaseConditionDetailData = vm.get('protocolBaseConditionDetailData'),
			params = {
				protocolBaseConditionId: protocolBaseConditionDetailData.protocolBaseConditionId,
				changeTimestamp: protocolBaseConditionDetailData.changeTimestamp
			};

		Ext.MessageBox.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (btn) {
			if (btn === 'yes') {
				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'protocolBaseCondition/deleteProtocolBaseCondition.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params)
					})
					.then(function (result) {
						if (result.success) {
							if (v.hasListener('datachanged')) {
								v.fireEvent('datachanged');  // to refresh browse tab
							}
							if (result.success) {
								PSAFS.MainTabPanel.remove(PSAFS.MainTabPanel.getActiveTab())
							}
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		});
	},

	onUploadTemplateClick: function () {
		this.getView().getBaseConditionTemplateUploadDialog().show();
	},

	onUploadTemplateDialogClose: function () {
		this.getView().getBaseConditionTemplateUploadDialog().hide();
	},

	onUploadTemplateSave: function (btn) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			fileUpload = btn.up('psafsBaseConditionTemplateUploadDialog').down('bcFileUploadField'),
			protocolBaseConditionDetailData = vm.get('protocolBaseConditionDetailData');

		if (fileUpload.uploadingFile === false) {
			const params = {
				protocolBaseConditionId: protocolBaseConditionDetailData.protocolBaseConditionId,
				documentId: fileUpload.getValue().id,
				changeTimestamp: protocolBaseConditionDetailData.changeTimestamp
			};

			this.getView().getBaseConditionTemplateUploadDialog().hide();

			v.setLoading();

			BC.utils.RequestUtils
				.ajax({
					url: 'protocolBaseCondition/uploadProtocolBaseConditionData.json',
					params: BC.utils.RequestUtils.encodeRequestParams(params)
				})
				.then(function (result) {
					if (result.success) {
						me.onRefresh();
					}
				}).always(v.setLoading.bind(v, false))
				.done();
		}
	},

	onDownloadTemplateClick: function () {
		const me = this,
			vm = me.getViewModel();

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolBaseCondition/getProtocolBaseConditionTemplate.json',
				params: { protocolBaseConditionId: vm.get('protocolBaseConditionId') }
			})
			.then(function (result) {
					const data = result.data;
					if (result.success && data) {
						BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", { "docId": data.id }, true);
					}
				}
			)
			.done();
	},

	/**
	 *
	 * @param {DataChanged} dataChangedArgs
	 */
	onSlaveTabDataChanged: function (dataChangedArgs) {

		var v = this.getView();

		if (v.hasListener('datachanged')) {
			v.fireEvent('datachanged', dataChangedArgs);
		}

		this.onRefresh(dataChangedArgs);
	},

	documentColumnRenderer: function (value, metaData, record) {
		var data = record.getData();

		if (Ext.isEmpty(value) || value === 0) {
			metaData.tdStyle = '';
			return '';
		} else {
			return BC.utils.LinkUtils.generateLink(value, function () {
				BC.utils.ResourceUtils.downloadFile("system/readDocument.downmedia", {
					docId: data.documentId
				}, true);
			});
		}
	},

	stateButtonClick: function () {
		const me = this,
			v = me.getView();
		let dlg = v.add({
			xtype: 'psafsBaseConditionStateModificationDialog'
		});
		dlg.on('datachanged', () => {
			v.fireEvent('datachanged');
			me.onRefresh();
		});
		dlg.show();
	},

	/**
	 * @param {String} mode
	 * @param {BC.view.tab.TabPanel} slaveTab
	 * @param {String} oldMode
	 */
	onSubTabModeChange: function (mode, slaveTab, oldMode) {
		this.getViewModel().set('isModificationPending', (mode === BC.utils.BehaviorUtils.modes.create || mode === BC.utils.BehaviorUtils.modes.edit));
	}
});