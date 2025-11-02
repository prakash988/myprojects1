/**
 * Mass Operation AddProtocol Dialog Controller
 *
 * @author ilja.meleskevic
 * @since 23/05/2024
 */
Ext.define('PSAFS.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMassOperationAddProtocolDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.TaskUtils',
		'BC.utils.TaskUtils'
	],


	onRefresh: function () {
		const vm = this.getViewModel();
		vm.getStore('gridStore').reload();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const me = this,
			vm = me.getViewModel(),
			/** @type {PSAFS.protocol.massoperation.AvailableProtocolMassModificationProtocolBrowseViewOTO} */
			d = data.data;

		//set own permission to enable bcTransactionSelectionGridPlugin functionality
		d.availableProtocolMassModificationProtocolBulkPermissionLevel = BC.EnumMetadata.permissionLevel.constants.ENABLED.name;

		vm.set('availableProtocolMassModificationData', d.data)
		vm.set('transactionId', d.transactionId)
		vm.notify();
		me.setTransactionId();
	},
	/**
	 * Set transactionId for bcTransactionSelectionGridPlugin
	 */
	setTransactionId: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			transactionSelectionPlugin = v.down('bcBrowseGridPanel').getPlugin('massOperationAddProtocolGridPlugin');

		transactionSelectionPlugin.transactionId = vm.get('transactionId');
		vm.set('transactionSelectionExtraParams', {
			protocolMassOperationId: vm.get('protocolMassOperationId')
		});
	},

	doClose: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/rollbackAvailableProtocolMassModificationProtocolTransaction.json',
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassOperationId'),
					transactionId: vm.get('transactionId')
				})
			})
			.then((result) => {
				if (result.success === true) {
					v.destroy();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onClose: function () {
		const me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doClose();
				}
			}
		);
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onAddSelectedProtocols: function (component, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		BC.utils.TaskUtils.runAsyncTaskProcess({
			requestConfig: {
				url: 'massOperation/createProtocolModificationDescriptorsAsyncProcess.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
					transactionId: vm.get('transactionId')
				})
			},
			renderTo: v.getEl(),
			processTitle: PSAFS.i18n.text.view.protocol.massOperation.addProtocolDialog.MassOperationAddProtocolDialogController.processTitle.ADDSELECTED,
			statusInterval: 1000,
			refreshType: 'progress',
			finishCallbackFn: () => {
				v.fireEvent('dataChanged');
				v.destroy()
			}
		});
	},


	/**
	 * @param {Ext.grid.column.Check} component
	 * @param {Number} rowIndex
	 * @param {Boolean} checked
	 * @param {Ext.data.Model} record
	 * @param {Ext.event.Event} e
	 */
	onBeforecheckchange: function (component, rowIndex, checked, record, e) {
		if (record.get('selectable')) {
			this.setTransactionId();
		} else {
			return false;
		}
	},

	/**
	 * @param {Ext.Component} view
	 * @param {HTMLElement} td
	 * @param {Number} cellIndex
	 * @param {Ext.data.Model} record
	 * @param {HTMLElement} tr
	 * @param {Number} rowIndex
	 * @param {Ext.event.Event} e
	 */
	onBeforeGridCellClick: function (view, td, cellIndex, record, tr, rowIndex, e) {
		const me = this,
			v = me.getView();
		if (record.get('selectable')) {
			const selectionModel = v.down('bcBrowseGridPanel').getSelectionModel();
			selectionModel.select(rowIndex);
			me.setTransactionId();
		} else {
			return false;
		}
	}

});