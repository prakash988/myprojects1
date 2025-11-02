/**
 * Sub Sub Channel Browse Tab Controller
 *
 * @author bretislav.kindl
 * @since 09.05.2023
 */
Ext.define('PSAFS.view.protocol.subSubChannel.SubSubChannelBrowseTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsSubSubChannelBrowseTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.channel.SubSubChannelItemOTOModel',
		'PSAFS.view.protocol.subSubChannel.detail.SubSubChannelDetailDialog'
	],

	onGridStoreResponseData: function (store, data) {
		const vm = this.getViewModel(),
			/** @type {PSAFS.protocol.channel.SubSubChannelBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel.metadata.subSubChannelCreationPermissionLevel.name,
			d.subSubChannelCreationPermissionLevel
		);
	},

	onRefresh: function () {
		const store = this.getViewModel().getStore('gridStore');

		if (store) {
			store.reload();
		}
	},

	onDetailClick: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			subSubChannelId = vm.get('selectedRecord').getData()[PSAFS.modelGen.protocol.channel.SubSubChannelItemOTOModel.metadata.subSubChannelId.name];

		let dlg = v.add({
			xtype: 'psafsSubSubChannelDetailDialog',
			viewModel: {
				data: {
					subSubChannelId: subSubChannelId
				}
			}
		});
		dlg.on('refresh', me.onRefresh, me);
		dlg.show();
	},

	onCreateNew: function () {
		const me = this,
			v = me.getView();

		let dlg = v.add({
			xtype: 'psafsSubSubChannelDetailDialog',
			viewModel: {
				data: {
					dialogMode: BC.utils.BehaviorUtils.modes.create
				}
			}
		});
		dlg.on('refresh', me.onRefresh, me);
		dlg.show();
	}
});