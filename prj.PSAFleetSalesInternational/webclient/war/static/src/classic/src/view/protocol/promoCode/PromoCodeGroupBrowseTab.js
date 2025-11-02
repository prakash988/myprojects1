/**
 * PromoCodeGroupBrowseTab
 *
 * @author priyanka.khatawate
 * @since 31-08-2020
 */
Ext.define('PSAFS.view.protocol.promoCode.PromoCodeGroupBrowseTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsPromoCodeGroupBrowseTab',

	requires: [
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.component.grid.ColumnFactory',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel',
		'PSAFS.modelGen.protocol.promocode.PromoCodeGroupItemOTOModel',
		'PSAFS.view.protocol.promoCode.PromoCodeGroupBrowseTabController',
		'PSAFS.view.protocol.promoCode.PromoCodeGroupBrowseTabViewModel',
		'PSAFS.view.protocol.promoCode.PromoCodeGroupDetailDialog'
	],


	viewModel: { type: 'psafsPromoCodeGroupBrowseTabViewModel' },
	controller: /*  */ 'psafsPromoCodeGroupBrowseTabController',

	title: PSAFS.i18n.text.PROMO_CODES_GROUPS1,

	layout: 'fit',

	lazyItems: [{
		xtype: 'psafsPromoCodeGroupDetailDialog',
		lazyConfigName: 'promoCodeGroupDetailDialog'
	}],

	bbar: [
		'->',
		PSAFS.component.Button.createButtonNew({
			text: PSAFS.i18n.text.CREATE_PROMO_CODE_GROUP,
			handler: 'onOpenNew',
			behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
			bind: {
				behavior: '{promoCodeGroupCreationBehavior}'
			}
		}),
		PSAFS.component.Button.createButtonDetail({
			handler: 'onOpenDetail',
			bind: {
				disabled: '{!selectedRecord}'
			}
		})
	],

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			bind: {
				store: '{gridStore}',
				gridConfig: '{gridConfig}',
				selection: '{selectedRecord}'
			},
			pagingConfig: {
				buttons: [

					'-'
				],
				prependButtons: true
			},
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.protocol.promocode.PromoCodeGroupBrowseViewOTOModel.metadata.promoCodeGroupListExportPermissionLevel.name
			},
			flex: 1,
			columns: function () {
				const metaData = PSAFS.modelGen.protocol.promocode.PromoCodeGroupItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.NAME,
						tooltip: PSAFS.i18n.text.NAME,
						metadata: metaData.promoCodeGroupName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.STATUS,
						tooltip: PSAFS.i18n.text.STATUS,
						metadata: metaData.state,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.common.DataLifecycleState.systemName,
							addEmptyValue: true,
							listConfig: {
								minWidth: 120
							}
						},
						cellTooltip: true
					}),
					PSAFS.component.grid.ColumnFactory.createdDateColumn(metaData.createdAt),
					PSAFS.component.grid.ColumnFactory.createdByUserColumn(metaData.createdByUserName),
					PSAFS.component.grid.ColumnFactory.changedDateColumn(metaData.changedAt),
					PSAFS.component.grid.ColumnFactory.changedByUserColumn(metaData.changedByUserName),
				]
			}  //columns end
		}  // browseGrid end
	]
});
