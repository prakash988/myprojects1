/**
 * Financial Approval Request Browse Controller
 *
 * @author bretislav.kindl
 * @since 07.06.2022
 */
Ext.define('PSAFS.view.finance.approval.detail.authorization.FinancialApprovalAuthorizationBrowseController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsFinancialApprovalAuthorizationBrowseController',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils',
		'BC.utils.LinkUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'PSAFS.IconClassMap',
		'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationITOModel',
		'PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel',
		'PSAFS.modelGen.protocol.discount.ProtocolCarModelItemOTOModel',
		'PSAFS.modelGen.protocol.request.ProtocolRequestCarModelItemOTOModel'
	],

	onRefresh: function () {
		const store = this.getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {

		var vm = this.getViewModel(),
			/** @type {PSAFS.finance.approval.authorization.FinancialApprovalAuthorizationBrowseViewOTO} */
			d = data.data;

		// vm.set(PSAFS.modelGen.finance.approval.request.FinancialApprovalRequestBrowseViewOTOModel.metadata.financialApprovalRequestCreationPermissionLevel.name, d.financialApprovalRequestCreationPermissionLevel);
	},

	onApprovalWorkflowDialogCancel: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('approvalWorkflowDialogRecord', null);
		v.getApprovalWorkflowDialog().hide();
	},

	onApprovalWorkflowDialogSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();

		v.setLoading(true);

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('approvalWorkflowDialogRecord'), PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationITOModel.metadata);
		params.financialApprovalAuthorizationId = vm.get('selectedRecord.' + PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel.metadata.financialApprovalAuthorizationId.name);

		BC.utils.RequestUtils
			.ajax({
				url: 'finance/modifyFinancialApprovalAuthorization.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					me.onApprovalWorkflowDialogCancel();
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {BC.LocalizedEnumOTO|String|null} value
	 * @param metadata
	 * @param {PSAFS.finance.approval.authorization.FinancialApprovalAuthorizationItemOTO} record
	 * @returns {string}
	 */
	authorizationStateRenderer: function (value, metadata, record) {
		if (metadata.column.metadata.name === PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel.metadata.authorizationState.name && BC.utils.BehaviorUtils.isEnabled(record.get(PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel.metadata.financialApprovalAuthorizationStateModificationPermissionLevel.name))) {
			metadata.tdCls += ' bc-editable-cell';
		}
		if (Ext.isObject(value)) {
			var newValue,
				iconMapper = PSAFS.IconClassMap,
				iconId = value.id,
				dataType = PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel.metadata.authorizationState.dataType,
				iconMapperClass;

			if (Ext.isObject(iconMapper[dataType].items[iconId])) {
				iconMapperClass = iconMapper[dataType].items[iconId].iconClass;
				newValue = '<div data-qtip="' + value.text + '"><i class="' + iconMapperClass + '"></i></div>';
			} else {
				newValue = value.text;
				Ext.log("Missing Icon Mapper Class: Could not find the icon mapper class for " + dataType + "in Grid column");
			}

			return newValue;
		}
		return value;
	},

	/**+
	 *
	 * @param {PSAFS.finance.approval.authorization.FinancialApprovalAuthorizationItemOTO} record
	 */
	openAuthorizationStateEditDialog: function (record){
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('approvalWorkflowDialogRecord', record.get());
		v.getApprovalWorkflowDialog().show();
	},

	onBeforeCellEdit: function (plugin, cell) {
		const me = this,
			m = PSAFS.modelGen.finance.approval.authorization.FinancialApprovalAuthorizationItemOTOModel.metadata;
		if (cell.field === m.authorizationState.name) {
			if (BC.utils.BehaviorUtils.isEnabled(cell.record.get(m.financialApprovalAuthorizationStateModificationPermissionLevel.name))) {
				me.openAuthorizationStateEditDialog(cell.record);
			}
		}
		return false;
	}
});