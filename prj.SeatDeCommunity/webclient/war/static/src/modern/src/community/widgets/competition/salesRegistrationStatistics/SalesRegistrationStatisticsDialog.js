/**
 *
 * @author adam.dressler
 * @since 13.02.2019
 */
Ext.define('SDSC.community.widgets.competition.salesRegistrationStatistics.SalesRegistrationStatisticsDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscSalesRegistrationStatisticsDialog',

	requires: [
		'BC.Button',
		'Ext.dataview.Component',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	controller: 'sdscSalesRegistrationStatisticsController',
	viewModel: { type: 'sdscSalesRegistrationStatisticsViewModel' },

	style: 'background-color: white !important',
	cls: 'dialog-scrollable',

	listeners: {
		show: 'onShow',

	},

	getSaleRegistrationForceValidationDialog: function () {
		const saleRegistrationId = this.getViewModel().get('saleRegistrationId');
		if (!this.saleRegistrationForceValidationDialog || this.saleRegistrationForceValidationDialog.isDestroyed) {
			this.saleRegistrationForceValidationDialog = this.add({
				xtype: 'sdscSaleRegistrationForceValidationDialog',
				viewModel: {
					data: {
						saleRegistrationId: saleRegistrationId
					}
				},
				listeners: {
					dataChanged: 'onShow'
				}
			});
		}
		return this.saleRegistrationForceValidationDialog;
	},

	width: 800,
	maxHeight: 600,
	scrollable: 'y',
	padding: 25,

	title: SDSC.i18n.text.BEWERTUNGSDETAILS,

	bbar: [
		{
			xtype: 'button',
			text: SDSC.i18n.text.FAHRZEUG_WERTEN,
			ui: 'action round small',
			bind: {
				permissionLevel: '{saleRegistrationForceValidationDataViewingPermissionLevel}'
			},
			handler: function (button) {
				const dialog = button.up('sdscSalesRegistrationStatisticsDialog').getSaleRegistrationForceValidationDialog();
				dialog.show();
			}
		},
		'->',
		BC.Button.createButtonClose(
			{
				iconCls: null,
				textAlign: 'center',
				handler: function () {
					this.up('sdscSalesRegistrationStatisticsDialog').destroy();
				},
				ui: 'round action'
			}
		)
	],

	items: [
		{
			xtype: 'componentdataview',
			style: 'background-color: white',
			layout: 'vbox',
			bind: {
				store: '{registrationStatisticsStore}'
			},
			itemConfig: {
				xtype: 'container',
				style: 'background-color: white',
				viewModel: true,
				padding: '0 0 20 0',
				items: [
					{
						escapeHtml: false,
						bind: {
							tpl: '<span class="{record.saleRegistrationEvaluationState}"> </span><span style="width: 100%"> {record.competitionName}' +
								'<tpl if="!Ext.isEmpty(\'{record.points}\')">' +
								'<span style="float: right; margin-right: 15px">' + SDSC.i18n.text.PUNKTE_ + ' {record.points}</span>' +
								'</tpl>' +
								' </span>'
						}
					},
					{
						style: 'border-bottom: 1px solid black'
					},
					{
						padding: '0 0 0 10',
						html: '<b>' + SDSC.i18n.text.GRUNDE__WARUM_FAHRZEUG_BISLANG_NICHT_GEWERTET_ + '</b>',
						hidden: true,
						bind: {
							hidden: '{showReasons}'
						}
					},
					{
						bind: {
							data: '{record.reasons}'
						},
						tpl: '<tpl for=".">' +
							'<div style="padding: 5px 0 0 20px">{.}</div>' +
							'</tpl>'
					},
					{
						height: 5,
						style: 'background: transparent: !important'
					}
				]
			}
		}
	]
});