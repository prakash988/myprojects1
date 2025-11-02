/**
 * Protocol Dealer Access Data Sub Tab
 *
 * @author priyanka.khatawate
 * @since 06-10-2020
 */
Ext.define('PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDataSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsProtocolDealerAccessDataSubTab',

	requires: [
		'BC.ToMetadata',
		'BC.component.form.FormPanel',
		'BC.component.form.RadioGroup',
		'BC.component.grid.FilterDateField',
		'BC.component.grid.GridPanel',
		'BC.component.grid.plugin.CellEditingPlugin',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessDataOTOModel',
		'PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel',
		'PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDataSubTabController',
		'PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDataSubTabViewModel',
		'PSAFS.view.protocol.detail.dealer.ProtocolDealerAccessDetailDialog'
	],

	controller: /* */  'psafsProtocolDealerAccessDataSubTabController',
	viewModel: { type: 'psafsProtocolDealerAccessDataSubTabViewModel' },

	lazyItems: [{ xtype: 'psafsProtocolDealerAccessDetailDialog', lazyConfigName: 'protocolDealerAccessDialog' }],

	title: PSAFS.i18n.text.customer.title.RELEASE,

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{dealerAccessSubTabMode}'
	},

	layout: 'fit',

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				permissionLevel: '{dealerAccessSubTabRecord.protocolDealerAccessDataModificationPermissionLevel}'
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
			maxWidth: 1300,
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					xtype: 'fieldset',
					title: PSAFS.i18n.text.customer.dealeraccess.title.DEALERACCESS,
					items: [
						{
							xtype: 'bcRadioGroup',
							vertical: true,
							columns: 1,
							metadata: PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessDataOTOModel.metadata.protocolDealerAccessType,
							dataPropertyName: BC.ToMetadata.KeyValueOTO.fields.id.name,
							anchor: '100%',
							reference: 'dealerAccessRadioGroup',
							defaults: {
								defaultBindProperty: null,
								height: 15
							}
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
					plugins: [{
						ptype: 'bcCellEditingPlugin',
						clicksToEdit: 1,
						listeners: {
							beforeedit: 'onBeforeCellEdit',
							edit: 'onCellEdit'
						}
					}],

					tbar: [
						PSAFS.component.Button.createButtonNew({
							text: undefined,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
							handler: 'onNewDealer',
							highlight: true
						}),
						PSAFS.component.Button.createButtonDelete({
							modeBehavior: undefined,
							text: undefined,
							handler: 'onDealerRemove',
							disabled: true,
							hidden: true,
							bind: {
								behavior: '{deleteButtonBehavior}'
							}
						})
					],

					columns: function () {
						const m = PSAFS.modelGen.protocol.dealer.ProtocolDealerAccessItemOTOModel.metadata,
							getCol = BC.utils.ClassicGridUtils.getColumnByType;

						return [
							{ xtype: 'rownumberer' },
							getCol({
								text: PSAFS.i18n.text.dealer.field.label.ACTIVE,
								metadata: m.active,
								width: 60,
								renderer: function (val) {
									return val ?
										'<div data-qtip="' + BC.i18n.text.common.item.trueText.TEXT + '"><i class="fa icon-boolean-column-checked"></i></div>' :
										'<div data-qtip="' + BC.i18n.text.common.item.falseText.TEXT + '"><i class="fa icon-boolean-column-unchecked"></i></div>'
								}
							}),
							getCol({
								text: PSAFS.i18n.text.dealer.grid.field.label.DEALERNUMBER,
								metadata: m.dealerNumber,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
								flex: 2,
								metadata: m.dealerName,
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.common.field.label.ZIP,
								metadata: m.zip,
								cellTooltip: true,
								width: 80
							}),
							getCol({
								text: PSAFS.i18n.text.common.field.label.CITY,
								metadata: m.city,
								cellTooltip: true,
								flex: 1
							}),
							getCol({
								text: PSAFS.i18n.text.common.field.label.SALESAREA,
								metadata: m.salesAreaName,
								cellTooltip: true,
								width: 65
							}),
							getCol({
								text: PSAFS.i18n.text.shortcut.BUSINESS_ZONE_MANAGER,
								tooltip: PSAFS.i18n.text.RESPONSIBLE_BUSINESS_ZONE_MANAGER,
								metadata: m.responsibleZoneManagerUserName,
								cellTooltip: true,
								flex: 1
							}),
							getCol({
								text: PSAFS.i18n.text.VALID_FROM,
								width: 120,
								metadata: m.validSince,
								renderer: 'validDateRenderer',
								editor: {
									xtype: 'bcFilterDateField',
									fieldStyle: 'text-align:center;'
								},
								cellTooltip: true
							}),
							getCol({
								text: PSAFS.i18n.text.VALID_TILL,
								width: 120,
								metadata: m.validUntil,
								renderer: 'validDateRenderer',
								editor: {
									xtype: 'bcFilterDateField',
									fieldStyle: 'text-align:center;'
								},
								cellTooltip: true,
							}),
							getCol({
								text: PSAFS.i18n.text.STATUS,
								metadata: m.state,
								cellTooltip: true,
								width: 120
							})
						]
					}
				}
			]
		}
	]
});
