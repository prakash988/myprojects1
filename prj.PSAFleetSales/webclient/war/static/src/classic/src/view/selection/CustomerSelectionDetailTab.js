/**
 * CustomerSelectionDetailTab
 *
 * @author Sreeraj Rajappan
 * @since 19-02-2018
 */
Ext.define('PSAFS.view.selection.CustomerSelectionDetailTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerSelectionDetailTab',

	requires: [
		'BC.component.form.DisplayField',
		'BC.component.form.FormPanel',
		'BC.component.form.TextField',
		'BC.component.grid.BrowseGridPanel',
		'BC.utils.BehaviorUtils',
		'BC.utils.ClassicGridUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.Table',
		'Ext.layout.container.VBox',
		'Ext.toolbar.Fill',
		'Ext.toolbar.Separator',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.customer.CustomerSelectionMemberItemOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel',
		'PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel',
		'PSAFS.view.common.customer.CustomerPersonsDialog',
		'PSAFS.view.selection.CreateCustomerSelectionDialog',
		'PSAFS.view.selection.CustomerSelectionDetailTabController',
		'PSAFS.view.selection.CustomerSelectionDetailTabViewModel',
		'PSAFS.view.selection.CustomerSelectionFilteredLookupDialog'
	],

	uses: [
		'PSAFS.view.customer.CustomerDetailTab'
	],

	viewModel: { type: 'psafsCustomerSelectionDetailTabViewModel' },
	controller: 'psafsCustomerSelectionDetailTabController',

	bind: {
		title: PSAFS.i18n.text.customer.selection.dlg.title.SELECTION + '-' + '{titleSuffix}'
	},

	lazyItems: [
		{
			xtype: 'psafsCreateCustomerSelectionDialog',
			lazyConfigName: 'createCustomerSelectionDialog'
		},
		{
			xtype: 'psafsCustomerPersonsDialog',
			lazyConfigName: 'customerPersonsDialog'
		},
		{
			xtype: 'psafsCustomerSelectionFilteredLookupDialog',
			lazyConfigName: 'customerSelectionFilteredLookupDialog'
		}
	],

	getCustomerDetailTabConfig: function () {
		return { xtype: 'psafsCustomerDetailTab' };
	},

	listeners: {
		render: 'onRender'
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	bbar: [
		'->',
		PSAFS.component.Button.createButtonDelete({
			highlight: true,
			handler: 'onDeleteCustomerSelection',
			behavior: BC.utils.BehaviorUtils.behaviors.HIDDEN,
			bind: {
				behavior: '{customerSelectionDeletionBehavior}'
			}
		})
	],

	items: [
		{
			xtype: 'bcFormPanel',
			padding: '0 10',
			bindToRecord: 'customerSelectionDetail',
			autoScroll: true,
			requiredFieldMarker: false,
			layout: {
				type: 'table',
				columns: 4
			},
			defaults: {
				xtype: 'container',
				margin: '0 0 0 10',
				minWidth: 260,
				height: 50,
				layout: {
					type: 'vbox',
					align: 'top'
				},
				defaults: {
					xtype: 'bcDisplayField',
					width: 250,
					labelWidth: 120,
					height: 10
				}
			},
			items: [
				{
					items: [
						{
							xtype: 'box',
							height: 18,
							html: PSAFS.i18n.text.customer.selection.field.label.SELECTIONNAME
						},
						{
							xtype: 'container',
							layout: 'hbox',
							height: 25,
							items: [
								{
									xtype: 'bcTextField',
									metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.customerSelectionName,
									behavior: BC.utils.BehaviorUtils.behaviors.READ_ONLY,
									bind: {
										behavior: '{selectionNameFieldBehavior}'
									}
								},
								PSAFS.component.Button.createButtonEdit({
									handler: 'onSelectionNameEdit',
									text: '',
									width: 24,
									height: 23,
									padding: '0'
								})
							]
						}
					]
				},
				{
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.CREATEAT,
							metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.createdAt,
							width: 300,
							labelWidth: 120,
							height: 10
						},
						{
							fieldLabel: PSAFS.i18n.text.customer.selection.field.label.LASTCHANGEDAT,
							metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.changedAt,
							width: 300,
							labelWidth: 120,
							height: 10
						}
					]
				},
				{
					items: [
						{
							fieldLabel: PSAFS.i18n.text.common.field.label.CREATEBYUSERNAME,
							metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.createdByUserName
						},
						{
							fieldLabel: PSAFS.i18n.text.customer.selection.field.label.LASTEXPORTEDAT,
							metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.exportedAt
						}
					]
				},
				{
					defaults: {
						xtype: 'bcDisplayField',
						width: 250,
						labelWidth: 150,
						height: 10
					},
					items: [
						{
							fieldLabel: PSAFS.i18n.text.customer.selection.CUSTOMERCOUNT,
							metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.customerCount
						},
						{
							fieldLabel: PSAFS.i18n.text.customer.selection.CUSTOMERPERSONCOUNT,
							metadata: PSAFS.modelGen.customer.selection.CustomerSelectionDetailOTOModel.metadata.customerPersonCount
						}
					]
				}
			]
		},
		{
			xtype: 'container',
			margin: 0,
			padding: 0,
			style: 'border: solid 1px #e7e7e7'
		},
		{
			xtype: 'bcBrowseGridPanel',
			gridConfig: 'later',
			pagingConfig: {
				buttons: [
					PSAFS.component.Button.createButtonNew({
						handler: 'onAddCustomerPersonIndividually',
						text: PSAFS.i18n.text.customer.selection.btn.label.ADDCUSTOMERPERSONINDIVIDUALLY,
						modeBehavior: null,
						bind: {
							behavior: '{addCustomerPersonBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDelete({
						handler: 'removeIndividually',
						text: PSAFS.i18n.text.customer.selection.btn.label.REMOVEINDIVIDUALLY,
						modeBehavior: null,
						bind: {
							behavior: '{removeCustomerPersonBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonNew({
						handler: 'onMarkForSelection',
						text: PSAFS.i18n.text.customer.selection.btn.label.MARKFORSELECTION,
						modeBehavior: null,
						bind: {
							behavior: '{markForSelectionBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonDelete({
						handler: 'removeSelection',
						text: PSAFS.i18n.text.customer.selection.btn.label.REMOVESELECTION,
						modeBehavior: null,
						bind: {
							behavior: '{removeSelectionBtnBehavior}'
						}
					}),
					PSAFS.component.Button.createButtonClose({
						handler: 'clearAllSelectionMembers',
						text: PSAFS.i18n.text.customer.selection.btn.label.CLEARSELECTION,
						modeBehavior: null,
						bind: {
							behavior: '{clearSelectionBtnBehavior}'
						}
					}),
					'-'
				],
				prependButtons: true
			},
			bind: {
				store: '{gridStore}',
				selection: '{selectedRecord}',
				gridConfig: '{gridConfig}'
			},
			flex: 1,
			exportConfig: {
				permissionFieldName: PSAFS.modelGen.customer.selection.CustomerSelectionMemberBrowseViewOTOModel.metadata.customerSelectionMemberListExportPermissionLevel.name
			},
			columns: function () {
				var fCustomerSelectionMemberItemOTO = PSAFS.modelGen.customer.CustomerSelectionMemberItemOTOModel.metadata,
					getCol = BC.utils.ClassicGridUtils.getColumnByType;

				return [
					getCol({
						text: PSAFS.i18n.text.dealer.field.label.DEALERNUMBER,
						metadata: fCustomerSelectionMemberItemOTO.dealerNumber,
						tooltip: PSAFS.i18n.text.dealer.field.label.DEALERNUMBER,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
						metadata: fCustomerSelectionMemberItemOTO.customerName,
						tooltip: PSAFS.i18n.text.customer.field.label.NAMEORCOMPANY,
						renderer: 'linkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.title.CONTACTPERSON,
						metadata: fCustomerSelectionMemberItemOTO.customerPersonName,
						tooltip: PSAFS.i18n.text.common.title.CONTACTPERSON,
						renderer: 'contactPersonLinkRenderer',
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STREET,
						metadata: fCustomerSelectionMemberItemOTO.street,
						tooltip: PSAFS.i18n.text.common.field.label.STREET,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.STREETNUMBER,
						metadata: fCustomerSelectionMemberItemOTO.streetNumber,
						tooltip: PSAFS.i18n.text.common.field.label.STREETNUMBER,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.ZIP,
						metadata: fCustomerSelectionMemberItemOTO.zip,
						tooltip: PSAFS.i18n.text.common.field.label.ZIP,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.CITY,
						metadata: fCustomerSelectionMemberItemOTO.city,
						tooltip: PSAFS.i18n.text.common.field.label.CITY,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.profile.field.label.BRANCH,
						metadata: fCustomerSelectionMemberItemOTO.customerBranchName,
						tooltip: PSAFS.i18n.text.customer.profile.field.label.BRANCH,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.customer.interest.field.label.INTEREST,
						metadata: fCustomerSelectionMemberItemOTO.customerInterests,
						tooltip: PSAFS.i18n.text.customer.interest.field.label.INTEREST,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.PHONE,
						metadata: fCustomerSelectionMemberItemOTO.phone,
						tooltip: PSAFS.i18n.text.common.field.label.PHONE,
						cellTooltip: true
					})
				]
			}  //columns end

		}  // browseGrid end
	]
});