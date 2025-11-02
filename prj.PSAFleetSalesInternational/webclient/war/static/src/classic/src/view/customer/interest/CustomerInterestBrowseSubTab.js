/**
 * CustomerInterestBrowseSubTab
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.customer.interest.CustomerInterestBrowseSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerInterestBrowseSubTab',

	requires: [
		'BC.component.form.BooleanCombo',
		'BC.component.form.LocalizedEnumCombo',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.toolbar.Separator',
		'PSAFS.EnumMetadata',
		'PSAFS.IconClassMap',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.admin.CustomerInterestItemOTOModel',
		'PSAFS.view.customer.interest.CustomerInterestBrowseSubTabController',
		'PSAFS.view.customer.interest.CustomerInterestBrowseSubTabViewModel',
		'PSAFS.view.customer.interest.CustomerInterestDetailDialog'
	],

	controller: /*  */ 'psafsCustomerInterestBrowseSubTabController',
	viewModel: { type: 'psafsCustomerInterestBrowseSubTabViewModel' },

	lazyItems: [{ xtype: 'psafsCustomerInterestDetailDialog', lazyConfigName: 'interestDialog' }],

	layout: 'fit',

	listeners: {
		render: 'onRender'
	},

	title: PSAFS.i18n.text.customer.title.INTERESTS,

	items: [
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onOpenNew',
						behavior: BC.utils.BehaviorUtils.behaviors.ENABLED,
						bind: {
							behavior: '{createBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDetail({
						handler: 'onOpenDetail',
						modeBehavior: undefined,
						disabled: true,
						bind: {
							disabled: '{!selectedRecord}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfigCode}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onOpenDetail'
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					metaData = PSAFS.modelGen.admin.CustomerInterestItemOTOModel.metadata;

				return [
					getCol({
						text: PSAFS.i18n.text.common.field.label.CREATEAT,
						tooltip: PSAFS.i18n.text.common.field.label.CREATEAT,
						metadata: metaData.createdAt,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
						tooltip: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
						metadata: metaData.createdByUserName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.interest.field.label.CUSTOMERINTERESTTYPE,
						tooltip: PSAFS.i18n.text.customer.interest.field.label.CUSTOMERINTERESTTYPE,
						metadata: metaData.customerInterestType,
						filter: {
							xtype: 'bcLocalizedEnumCombo',
							enumName: PSAFS.EnumMetadata.customer.CustomerInterestType.systemName,
							addEmptyValue: true
						},
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.interest.field.label.INTERESTGROUP,
						tooltip: PSAFS.i18n.text.customer.interest.field.label.INTERESTGROUP,
						metadata: metaData.customerInterestGroupName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.interest.field.label.INTEREST,
						tooltip: PSAFS.i18n.text.customer.interest.field.label.INTEREST,
						metadata: metaData.customerInterestName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.ACTIVE,
						tooltip: PSAFS.i18n.text.customer.field.label.ACTIVE,
						metadata: metaData.isActive,
						cellTooltip: true,
						filter: {
							xtype: 'bcBooleanCombo',
							iconMapper: PSAFS.IconClassMap,
							addEmptyValue: true
						},
						iconMapper: PSAFS.IconClassMap,
						iconOnly: true
					})
				];
			}
		}
	]
});