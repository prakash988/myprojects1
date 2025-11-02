/**
 * Sub Sub Channel Browse Tab
 *
 * @author bretislav.kindl
 * @since 09.05.2023
 */
Ext.define('PSAFS.view.protocol.subSubChannel.browse.SubSubChannelBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsSubSubChannelBrowseTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.KeyValueCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.store.KeyValueStore',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.IconClassMap',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.channel.SubSubChannelItemOTOModel',
		'PSAFS.view.protocol.subSubChannel.SubSubChannelBrowseTabController',
		'PSAFS.view.protocol.subSubChannel.SubSubChannelBrowseTabViewModel'
	],

	viewModel: { type: 'psafsSubSubChannelBrowseTabViewModel' },
	controller: /*  */ 'psafsSubSubChannelBrowseTabController',

	title: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.TITLE,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.channel.SubSubChannelBrowseViewOTOModel.metadata.subSubChannelListExportPermissionLevel.name
			},
			listeners: {
				itemdblclick: 'onDetailClick'
			},
			flex: 1,
			pagingConfig: {
				buttons: [
					BC.component.Button.createButtonNew({
						handler: 'onCreateNew',
						hidden: true,
						bind: {
							behavior: '{btnNewBehavior}'
						}
					}),
					BC.component.Button.createButtonDetail({
						handler: 'onDetailClick',
						highlight: true,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.channel.SubSubChannelItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.ACTIVE,
						tooltip: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.tooltip.ACTIVE,
						metadata: metaData.active,
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.MARKETNAME,
						tooltip: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.tooltip.MARKETNAME,
						metadata: metaData.marketName,
						filter: {
							xtype: 'bcKeyValueCombo',
							store: {
								type: 'bcKeyValueStore',
								url: 'subSubChannel/readAvailableFilterMarketNameList.json',
								addEmptyValue: true
							}
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.SUBSUBCHANNELCODE,
						tooltip: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.tooltip.SUBSUBCHANNELCODE,
						metadata: metaData.subSubChannelCode,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.SUBSUBCHANNELNAME,
						tooltip: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.tooltip.SUBSUBCHANNELNAME,
						metadata: metaData.subSubChannelName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.VALIDSINCE,
						tooltip: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.tooltip.VALIDSINCE,
						metadata: metaData.validSince,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.VALIDUNTIL,
						tooltip: PSAFS.i18n.text.view.protocol.subSubChannel.SubSubChannelBrowseTab.column.tooltip.VALIDUNTIL,
						metadata: metaData.validUntil,
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
				]
			}  //columns end
		}  // browseGrid end
	]
});