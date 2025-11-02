/**
 * Sub Sub Channel Detail Dialog Controller
 *
 * @author bretislav.kindl
 * @since 09.05.2023
 */
Ext.define('PSAFS.view.protocol.subSubChannel.detail.SubSubChannelDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsSubSubChannelDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RecordUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.channel.ChangedSubSubChannelITOModel',
		'PSAFS.modelGen.protocol.channel.NewSubSubChannelITOModel'
	],

	onRefresh: function () {
		const me = this,
			v = this.getView(),
			vm = me.getViewModel(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'subSubChannel/readSubSubChannelDetailForNew.json'
				: 'subSubChannel/readSubSubChannelDetail.json';

		let params = {};

		if (dialogMode !== BC.utils.BehaviorUtils.modes.create) {
			params.subSubChannelId = vm.get('subSubChannelId');
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				/**
				 * @type{PSAFS.protocol.channel.SubSubChannelDetailOTO}
				 */
				const data = result.data;
				if (result.success && data) {
					vm.set('dialogData', data);
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onSave: function () {
		const me = this;
		if (this.getView().getForm().isDirty()) {
			BC.Msg.confirm(
				BC.i18n.text.common.dlg.confirm.TITLE,
				PSAFS.i18n.text.protocol.subSubChannel.detail.SubSubChannelDetailDialog.edit_confirmation_message.TEXT,
				function (button) {
					if (button === 'yes') {
						me.doSave();
					} else {
						me.onCloseDialog();
					}
				});
		}
	},

	doSave: function () {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dialogMode = vm.get('dialogMode'),
			url = (dialogMode === BC.utils.BehaviorUtils.modes.create)
				? 'subSubChannel/createSubSubChannel.json'
				: 'subSubChannel/modifySubSubChannel.json';

		let params = (dialogMode === BC.utils.BehaviorUtils.modes.create)
			? BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.protocol.channel.NewSubSubChannelITOModel.metadata)
			: BC.utils.RecordUtils.getByTOMetadata(vm.get('dialogData'), PSAFS.modelGen.protocol.channel.ChangedSubSubChannelITOModel.metadata);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				tContext: vm.get('tContext'),
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
				if (result.success) {
					if (result.data) {
						vm.set('subSubChannelId', result.data.id);
					}
					v.fireEvent('refresh');
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onEdit: function (component, e) {
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
	},


	onCancel: function () {
		const me = this,
			v = this.getView();
		this.getViewModel().set('dialogMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onCloseDialog: function () {
		this.getView().destroy();
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onDelete: function (component, e) {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.Msg.confirm(
			BC.i18n.text.common.dlg.deleteItem.TITLE,
			PSAFS.i18n.text.protocol.subSubChannel.detail.SubSubChannelDetailDialog.remove_message.TEXT,
			function (button) {
				if (button === 'yes') {
					v.setLoading();

					let params = {
						subSubChannelId: vm.get('dialogData.subSubChannelId'),
						changeTimeStamp: vm.get('dialogData.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'subSubChannel/deleteSubSubChannel.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('refresh');
								me.onCloseDialog();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},

	/**
	 * @param {Ext.button.Button} component
	 * @param {Event} e
	 */
	onTerminate: function (component, e) {
		const me = this,
			vm = this.getViewModel(),
			v = this.getView();

		BC.Msg.confirm(
			PSAFS.i18n.text.protocol.subSubChannel.detail.SubSubChannelDetailDialog.TITLE_TERMINATE,
			PSAFS.i18n.text.protocol.subSubChannel.detail.SubSubChannelDetailDialog.TERMINATE_MESSAGE
			, function (button) {
				if (button === 'yes') {
					v.setLoading();

					let params = {
						subSubChannelId: vm.get('dialogData.subSubChannelId'),
						changeTimeStamp: vm.get('dialogData.changeTimestamp')
					};

					BC.utils.RequestUtils
						.ajax({
							url: 'subSubChannel/terminateSubSubChannel.json',
							params: BC.utils.RequestUtils.encodeRequestParams(params)
						})
						.then(function (result) {
							if (result.success) {
								v.fireEvent('refresh');
								me.onRefresh();
							}
						}).always(v.setLoading.bind(v, false))
						.done();
				}
			});
	},
});