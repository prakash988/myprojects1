/**
 * ContactPartnerListSubTab
 *
 * @author Sreeraj Rajappan
 * @since 07-02-2018
 */
Ext.define('PSAFS.view.contact.partner.ContactPartnerListSubTab', {
	extend: 'BC.view.panel.SlaveTab',
	alias: 'widget.psafsContactPartnerListSubTab',

	requires: [
		'BC.component.grid.GridPanel',
		'BC.component.grid.column.RowNumbererColumn',
		'BC.utils.ClassicGridUtils',
		'Ext.grid.column.Check',
		'PSAFS.component.Button',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactParticipantOTOModel',
		'PSAFS.view.contact.partner.ContactPartnerListSubTabController',
		'PSAFS.view.contact.partner.ContactPartnerListSubTabViewModel'
	],

	uses: [
		'PSAFS.view.common.partner.CustomerPersonDetailDialog',
		'PSAFS.view.contact.partner.AddContactParticipantDialog',
		'PSAFS.view.dealer.contact.DealerContactPersonDetailDialog'
	],

	controller: 'psafsContactPartnerListSubTabController',
	viewModel: {
		type: 'psafsContactPartnerListSubTabViewModel'
	},

	lazyItems: [
		{
			xtype: 'psafsCustomerPersonDetailDialog',
			lazyConfigName: 'customerContactPersonDialog'
		},
		{
			xtype: 'psafsAddContactParticipantDialog',
			lazyConfigName: 'addContactParticipantDialog'
		},
		{
			xtype: 'psafsDealerContactPersonDetailDialog',
			lazyConfigName: 'dealerContactPersonDetailDialog'
		}
	],

	layout: 'fit',

	listeners: {
		render: 'onRefresh',
		activate: 'onActivateRefresh'
	},

	title: PSAFS.i18n.text.common.title.CONTACTPERSON,

	items: [
		{
			xtype: 'bcGridPanel',
			sortable: false,
			layout: 'fit',
			gridConfig: null,
			tbar: [
				PSAFS.component.Button.createButtonNew({
					handler: 'onCreateContactPerson',
					text: PSAFS.i18n.text.customer.btn.CREATECUSTOMERPERSON,
					modeBehavior: undefined,
					bind: {
						behavior: '{createBtnBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonNew({
					handler: 'onCreateContactOtherPerson',
					text: PSAFS.i18n.text.contact.btn.CREATECONTACTPERSON,
					modeBehavior: undefined,
					bind: {
						behavior: '{createOtherPersonBtnBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonEdit({
					handler: 'onEdit',
					modeBehavior: undefined,
					bind: {
						behavior: '{editBtnBehavior}'
					}
				}),
				PSAFS.component.Button.createButtonDetail({
					handler: 'onBtnDetail',
					modeBehavior: undefined,
					bind: {
						behavior: '{editBtnBehavior}'
					}
				})
			],
			bind: {
				store: '{contactPartnerListGridStore}',
				selection: '{selectedRecord}'
			},
			flex: 1,
			listeners: {
				itemdblclick: 'onBtnDetail'
			},
			viewConfig:{
				markDirty:false
			},
			columns: function () {

				var getCol = BC.utils.ClassicGridUtils.getColumnByType,
					metaData = PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata;

				return [
					{
						xtype: 'bcRowNumbererColumn'
					},
					getCol({
						xtype: 'checkcolumn',
						metadata: metaData.participating,
						width: 50,
						sortable: false,
						listeners: {
							beforecheckchange: 'onBeforeCheckChange'
						}
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						tooltip: PSAFS.i18n.text.common.field.label.FIRSTNAME,
						metadata: metaData.firstName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.LASTNAME,
						tooltip: PSAFS.i18n.text.common.field.label.LASTNAME,
						metadata: metaData.lastName,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.PHONE,
						tooltip: PSAFS.i18n.text.common.field.label.PHONE,
						metadata: metaData.phone,
						cellTooltip: true
					}),
					getCol({
						text: PSAFS.i18n.text.common.field.label.EMAIL,
						tooltip: PSAFS.i18n.text.common.field.label.EMAIL,
						metadata: metaData.email,
						cellTooltip: true
					})
				];
			}
		}
	]
});