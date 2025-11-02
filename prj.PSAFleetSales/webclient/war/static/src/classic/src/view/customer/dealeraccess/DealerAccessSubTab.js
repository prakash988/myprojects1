/**
 * Dealer access SubTab
 *
 * @author Adam.Dressler
 * @since 08.02.2018
 */
Ext.define('PSAFS.view.customer.dealeraccess.DealerAccessSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsDealerAccessSubTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.FormPanel',
		'BC.component.form.RadioGroup',
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.VBox',
		'PSAFS.EnumMetadata',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerDealerAccessDataOTOModel',
		'PSAFS.modelGen.dealer.DealerInfoOTOModel',
		'PSAFS.view.customer.dealeraccess.DealerAccessBrowseSubTabController',
		'PSAFS.view.customer.dealeraccess.DealerAccessDetailDialog',
		'PSAFS.view.customer.dealeraccess.DealerAccessSubTabViewModel'
	],

	controller: 'psafsDealerAccessBrowseSubTabController',
	viewModel: {
		type: 'psafsDealerAccessSubTabViewModel'
	},

	listeners: {
		render: 'onRefresh'
	},

	lazyItems: [{ xtype: 'psafsDealerAccessDetailDialog', lazyConfigName: 'dealerAccessDialog' }],

	title: PSAFS.i18n.text.customer.title.RELEASE,

	modeHolder: true,
	bind: {
		mode: '{dealerAccessSubTabMode}'
	},

	layout: 'fit',

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			behavior: BC.utils.BehaviorUtils.behaviors.DISABLED.name,
			bind: {
				behavior: '{customerDealerAccessModificationPermission}'
			}
		}),
		PSAFS.component.Button.createButtonSave({
			handler: 'onSave',
			formBind: true,
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		}),
		PSAFS.component.Button.createButtonCancel({
			handler: 'onEditCancel',
			modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.enabledForEditOnly
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			bindToRecord: 'dealerAccessSubTabRecord',
			markEditableFields: true,
			maxWidth: 900,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.customer.dealeraccess.title.DEALERACCESS,
					items:[
						{
							xtype: 'bcRadioGroup',
							vertical: true,
							columns: 1,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly,
							metadata: PSAFS.modelGen.customer.CustomerDealerAccessDataOTOModel.metadata.customerDealerAccessType,
							dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
							anchor: '100%',
							defaults: {
								defaultBindProperty: null,
								height: 15
							},
							items: [
								{
									boxLabel:PSAFS.i18n.text.customer.dealeraccess.field.label.ACCESIBLEFORPARTICULARDEALERS,
									inputValue: PSAFS.EnumMetadata.customer.CustomerDealerAccessType.constants.ACCESSIBLE_FOR_PARTICULAR_DEALERS.name,
									checked: true
								},
								{
									boxLabel: PSAFS.i18n.text.customer.dealeraccess.field.label.ACCESIBLEFORALLDEALERS,
									inputValue: PSAFS.EnumMetadata.customer.CustomerDealerAccessType.constants.ACCESSIBLE_FOR_ALL_DEALERS.name
								},
								{
									boxLabel: PSAFS.i18n.text.customer.dealeraccess.field.label.NOTACCESIBLE,
									inputValue: PSAFS.EnumMetadata.customer.CustomerDealerAccessType.constants.NOT_ACCESSIBLE.name
								}
							]
						}
					]
				},
				{
					xtype: 'bcGridPanel',
					height: 260,
					hidden: true,
					style: {
						border: '1px solid LightGray'
					},
					bind: {
						hidden: '{dealerGridHidden}',
						store: '{dealerAccessStore}',
						selection: '{dealerAccessGridSelection}'
					},

					tbar:  [
						PSAFS.component.Button.createButtonNew({
							text: undefined,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: 'onNewDealer',
							highlight: true
						}),
						PSAFS.component.Button.createButtonDelete({
							modeBehavior: undefined,
							text: undefined,
							handler: 'onRemoveDealer',
							disabled: true,
							hidden: true,
							bind: {
								disabled: '{deleteButtonBehavior.disabled}',
								hidden: '{deleteButtonBehavior.hidden}'
							}
						})
					],

					columns: function () {
						var customerSubsidiaryInfoOTO = PSAFS.modelGen.dealer.DealerInfoOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							{ xtype: 'rownumberer' },
							getCol({
								text: PSAFS.i18n.text.dealer.field.label.ACTIVE,
								metadata: customerSubsidiaryInfoOTO.active,
								width : 60,
								renderer: function (val) {
									return val ?
										'<div data-qtip="' + BC.i18n.text.common.item.trueText.TEXT + '"><i class="fa icon-boolean-column-checked"></i></div>' :
										'<div data-qtip="' + BC.i18n.text.common.item.falseText.TEXT + '"><i class="fa icon-boolean-column-unchecked"></i></div>'
								}
							}),
							getCol({
								text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
								metadata: customerSubsidiaryInfoOTO.dealerNumber,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
								flex: 1,
								metadata: customerSubsidiaryInfoOTO.dealerName,
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.common.field.label.ZIP,
								metadata: customerSubsidiaryInfoOTO.zip,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text:  PSAFS.i18n.text.common.field.label.CITY,
								metadata: customerSubsidiaryInfoOTO.city,
								cellTooltip: true,
								width: 150
							}),
							getCol({
								text: PSAFS.i18n.text.common.field.label.SALESAREA,
								metadata: customerSubsidiaryInfoOTO.salesAreaName,
								cellTooltip: true,
								width: 65
							}),
							getCol({
								text: PSAFS.i18n.text.common.field.label.KEYACCOUNTMANAGER,
								metadata: customerSubsidiaryInfoOTO.responsibleSalesAreaKamUserName,
								cellTooltip: true,
								width: 150
							})
						]
					}
				}
			]
		}
	]
});