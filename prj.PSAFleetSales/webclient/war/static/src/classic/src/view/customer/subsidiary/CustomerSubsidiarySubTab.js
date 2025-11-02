/**
 * CustomerProfile SubTab
 *
 * @author Adam.Dressler
 * @since 06.02.2018
 */
Ext.define('PSAFS.view.customer.subsidiary.CustomerSubsidiarySubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsCustomerSubsidiarySubTab',

	requires: [
		'BC.component.Button',
		'BC.component.form.FileUploadField',
		'BC.component.form.FormPanel',
		'BC.component.grid.GridPanel',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.form.FieldSet',
		'Ext.grid.column.RowNumberer',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel',
		'PSAFS.modelGen.customer.CustomerSubsidiaryInfoOTOModel',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiaryDetailDialog',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiarySubTabController',
		'PSAFS.view.customer.subsidiary.CustomerSubsidiarySubTabViewModel'
	],

	viewModel: { type: 'psafsCustomerSubsidiarySubTabViewModel' },
	controller: 'psafsCustomerSubsidiarySubTabController',

	title: PSAFS.i18n.text.customer.subsidiary.title.SUBSIDIARIES,

	lazyItems: [{ xtype: 'psafsCustomerSubsidiaryDetailDialog', lazyConfigName: 'subsidiaryDialog' }],

	layout: {
		type: 'vbox'
	},

	listeners: {
		render: 'onRefresh'
	},

	modeHolder: true,
	bind: {
		mode: '{subsidiarySubTabMode}'
	},

	tbar: [
		PSAFS.component.Button.createButtonEdit({
			handler: 'onEdit',
			bind: {
				modeBehavior: '{subsidiaryModificationModeBehavior}'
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
			bindToRecord: 'subsidiarySubTabRecord',
			bodyPadding: '0 10',
			items: [
				{
					xtype: 'fieldset',
					title: '<strong>' + PSAFS.i18n.text.customer.subsidiary.title.SUBSIDIARYLIST + '</strong>',
					width: 730,
					margin: '0',
					items: [
						{
							xtype: 'bcGridPanel',
							title: '',
							height: 200,
							tbar: [
								PSAFS.component.Button.createButtonNew({
									text: undefined,
									modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.hiddenForViewOnly,
									handler: 'onNewSubsidiary',
									highlight: true
								}),
								PSAFS.component.Button.createButtonDelete({
									modeBehavior: undefined,
									text: undefined,
									handler: 'onRemoveSubsidiary',
									disabled: true,
									hidden: true,
									bind: {
										disabled: '{deleteButtonBehavior.disabled}',
										hidden: '{deleteButtonBehavior.hidden}'
									}
								})
							],
							bind: {
								store: '{subsidiaryStore}',
								selection: '{subsidiaryGridSelection}'
							},

							columns: function () {
								var customerSubsidiaryInfoOTO = PSAFS.modelGen.customer.CustomerSubsidiaryInfoOTOModel.metadata,
									getCol = BC.utils.ClassicGridUtils.getColumnByType;

								return [
									{ xtype: 'rownumberer' },
									getCol({
										text: PSAFS.i18n.keys.customer.field.label.BUSINESSCUSTOMERNUMBER,
										metadata: customerSubsidiaryInfoOTO.businessCustomerNumber,
										width: 60
									}),
									getCol({
										text: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
										metadata: customerSubsidiaryInfoOTO.customerName,
										cellTooltip: true,
										width: 150
									}),
									getCol({
										text: PSAFS.i18n.text.common.field.label.CITY,
										metadata: customerSubsidiaryInfoOTO.city,
										width: 100
									}),
									getCol({
										text: PSAFS.i18n.text.common.field.label.ZIP,
										metadata: customerSubsidiaryInfoOTO.zip,
										width: 60
									}),
									getCol({
										text: PSAFS.i18n.text.dealer.field.label.DEALERNUMBER,
										metadata: customerSubsidiaryInfoOTO.dealerNumber,
										width: 80
									}),
									getCol({
										text: PSAFS.i18n.text.dealer.grid.column.title.DEALERNAME,
										metadata: customerSubsidiaryInfoOTO.dealerName,
										cellTooltip: true,
										width: 150
									}),
									getCol({
										text: PSAFS.i18n.text.customer.grid.column.title.ISLOCALDEALER,
										metadata: customerSubsidiaryInfoOTO.isLocalDealer,
										width: 50,
										renderer: function (val) {
											return val ?
												'<div data-qtip="' + val + '"><i class="fa icon-boolean-column-checked"></i></div>' :
												'<div data-qtip="' + val + '"><i class="fa icon-boolean-column-unchecked"></i></div>'
										}
									})
								]
							}
						}
					]
				},
				{
					xtype: 'fieldset',
					title: '<strong>' + PSAFS.i18n.text.customer.subsidiary.EXTERNALSUBSIDIARYLIST + '</strong>',
					height: 80,
					width: 450,
					layout: {
						type: 'vbox'
					},
					margin: '10 0 0 0',
					items: [
						{
							xtype: 'bcFileUploadField',
							reference: 'customerDocumentFileUploadField',
							width: '100%',
							height: 24,
							margin: '15 0 0 0',
							downloadAllowed: true,
							listeners: {
								download: 'onDocumentClick'
							},
							required: false,
							modeBehavior: BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly,
							fieldLabel: '',
							metadata: PSAFS.modelGen.customer.CustomerSubsidiaryDataOTOModel.metadata.externalCustomerSubsidiaryDocument,
							fileField: {
								emptyText: BC.i18n.text.common.msg.attachDocument.TEXT,
								hidden: true
							}
						}
					]
				}
			]
		}
	]
});