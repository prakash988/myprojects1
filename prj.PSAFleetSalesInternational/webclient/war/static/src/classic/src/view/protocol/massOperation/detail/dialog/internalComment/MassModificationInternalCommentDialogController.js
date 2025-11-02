/**
 * MassModificationInternalCommentDialog Controller
 *
 * @author bretislav.kindl
 * @since 17.06.2024
 */
Ext.define('PSAFS.view.protocol.massOperation.detail.dialog.internalComment.MassModificationInternalCommentDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsMassModificationInternalCommentDialogController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationInternalCommentITOModel'
	],

	onRefresh: function () {
		let vm = this.getViewModel(),
			v = this.getView();
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/readProtocolMassModificationInternalCommentData.json',
				params: {
					protocolMassOperationId: vm.get('protocolMassModificationDetailData.protocolMassOperationId'),
					tContext: vm.get('tContext')
				}
			})
			.then(function (result) {
				if (result.success) {
					/**
					 * @type {PSAFS.protocol.massoperation.ProtocolMassModificationInternalCommentDataOTO} data
					 */
					let data = result.data;
					vm.set('internalCommentData', data);
				}
			}).always(function () {
			v.setLoading(false);
		}).done();
	},

	onInternalCommentSave: function (btn) {
		let vm = this.getViewModel(),
			me = this,
			dlg = btn.up('bcFormDialogWindow');
		dlg.setLoading(true);

		let params = BC.utils.RecordUtils.getByTOMetadata(vm.get('internalCommentData'), PSAFS.modelGen.protocol.massoperation.ProtocolMassModificationInternalCommentITOModel.metadata);
		BC.utils.RequestUtils
			.ajax({
				url: 'massOperation/modifyProtocolMassModificationInternalComment.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					me.onCancel();
				}
			}).always(function () {
			dlg.setLoading(false);
		}).done();
	},

	onClose: function () {
		this.getView().destroy();
	},

	onEdit: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancel: function () {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	}
});