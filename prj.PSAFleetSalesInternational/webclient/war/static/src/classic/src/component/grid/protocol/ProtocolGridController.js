/**
 * Protocol Grid Controller
 *
 * @author Vivek.gn
 * @since 24-09-2020
 */
Ext.define('PSAFS.component.grid.protocol.ProtocolGridController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsProtocolGridController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n',
		'PSAFS.view.protocol.massCreation.ForCustomerCreationDialog'

	],

	uses: [
		'BC.utils.DateUtils',
		'PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.ProtocolItemOTOModel'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onBtnDetail: function () {
		const v = this.getView(),
			vm = this.getViewModel(),
			/**
			 * @type {PSAFS.protocol.ProtocolItemOTO} data
			 */
			data = vm.get('selectedRecord').getData(),
			protocolId = Ext.isObject(data) ? data.protocolId : null,
			protocolCode = Ext.isObject(data) ? data.protocolCode : null;

		PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							protocolId: protocolId,
							mandantContext: vm.get('mandantContext'),
							protocolCode: protocolCode
						}
					}
				},
				v.getProtocolDetailTabConfig())
		);
	},

	onNewProtocol: function () {
		PSAFS.MainTabPanel.openNewProtocolDetailTab(this.getViewModel().get('customerId'));
	},

	onNewForCustomerCreationDialog: function () {
		const me = this,
			forCustomerCreationDialog = me.getView().add(PSAFS.view.protocol.massCreation.ForCustomerCreationDialog.openForCustomerCreationDialog(
			this.getViewModel().get('customerId')
		));
		forCustomerCreationDialog.on('datachanged', (protocolMassOperationId) => {
			PSAFS.MainTabPanel.openMassOperationDetailTab(protocolMassOperationId);
		})
		forCustomerCreationDialog.show();
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.ProtocolBrowseViewOTO} */
			d = data.data;

		vm.set(PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCreationPermissionLevel.name, d.protocolCreationPermissionLevel);
		vm.set(PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCreationProblemList.name, d.protocolCreationProblemList);
		vm.set(PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.customerProtocolMassCreationPermissionLevel.name, d.customerProtocolMassCreationPermissionLevel);
		vm.set(PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.customerProtocolMassCreationProblemList.name, d.customerProtocolMassCreationProblemList);
		vm.set(PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolCarModelOverlappingReportGenerationPermissionLevel.name, d.protocolCarModelOverlappingReportGenerationPermissionLevel);
		vm.set(PSAFS.modelGen.protocol.ProtocolBrowseViewOTOModel.metadata.protocolSolicitationCreationPermissionLevel.name, d.protocolSolicitationCreationPermissionLevel);
	},


	/**
	 *
	 * @param {String | Date} value - validSince
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.protocol.ProtocolItemOTOModel} record
	 * @returns {String}
	 */
	validSinceRenderer: function (value, metaData, record) {
		let r = '';
		if (value) {
			r = BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
			if (record.get(PSAFS.modelGen.protocol.ProtocolItemOTOModel.metadata.validSinceWarning.name)) {
				const tooltip = 'data-qtip="' +
					PSAFS.i18n.text.protocolGrid.tooltip.ORIGINAL_VALID_SINCE + ': ' +
					BC.utils.DateUtils.formatDate(record.get(PSAFS.modelGen.protocol.ProtocolItemOTOModel.metadata.originalValidSince.name), BC.utils.DateUtils.formats.DATE_ONLY) + '"';

				r = '<span style="color:red" ' + tooltip + ' >' + r + '</span>';
			}
		}
		return r;
	},

	/**
	 *
	 * @param {String | Date} value - validUntil
	 * @param {Object} metaData
	 * @param {PSAFS.modelGen.protocol.ProtocolItemOTOModel} record
	 * @returns {String}
	 */
	validUntilRenderer: function (value, metaData, record) {
		let r = '';
		if (value) {
			r = BC.utils.DateUtils.formatDate(value, BC.utils.DateUtils.formats.DATE_ONLY);
			if (record.get(PSAFS.modelGen.protocol.ProtocolItemOTOModel.metadata.validUntilWarning.name)) {
				const tooltip = 'data-qtip="' +
					PSAFS.i18n.text.protocolGrid.tooltip.ORIGINAL_VALID_UNTIL + ': ' +
					BC.utils.DateUtils.formatDate(record.get(PSAFS.modelGen.protocol.ProtocolItemOTOModel.metadata.originalValidUntil.name), BC.utils.DateUtils.formats.DATE_ONLY) + '"';

				r = '<span style="color:red" ' + tooltip + ' >' + r + '</span>';
			}
		}
		return r;
	},

	onNewSolicitation: function () {
		const me = this,
			vm = me.getViewModel();
		PSAFS.MainTabPanel.openProtocolSolicitationDetailTab(vm.get('customerId'), null, BC.utils.BehaviorUtils.modes.create);
	},

	onLeadTimeInDaysRenderer: function (value, metaData, record) {
		if (!Ext.isEmpty(value)) {
			return value + ' ' + PSAFS.i18n.text.component.grid.protocol.ProtocolGrid.column.paymentTermLeadTimeInDays.renderer.DAYS
		}
		return ''
	},


});