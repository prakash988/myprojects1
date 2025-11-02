/**
 * Customer Scoring Info Controller
 *
 * @author ilja.meleskevic
 * @since 26/09/2023
 */
Ext.define('PSAFS.view.customer.profile.scoringInfo.CustomerScoringInfoController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerScoringInfoController',

	requires: [
		'BC.component.form.DisplayField',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.LinkUtils',
		'BC.utils.NumberUtils',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'PSAFS.i18n'
	],


	onRender: function () {
		this.renderCustomerScoringInfoFieldset();
	},


	generateProtocolRequestLink: function () {
		const me = this,
			vm = me.getViewModel(),
			protocolRequestCode = vm.get('customerScoringInfo.protocolRequestCode'),
			protocolId = vm.get('customerScoringInfo.protocolId'),
			protocolRequestId = vm.get('customerScoringInfo.protocolRequestId');

		if (BC.utils.BehaviorUtils.isEnabled(vm.get('customerScoringInfo.protocolRequestViewingPermissionLevel'))) {
			return BC.utils.LinkUtils.generateLink(protocolRequestCode, function () {
				PSAFS.MainTabPanel.openProtocolRequestDetailTab(protocolId, protocolRequestId);
			})
		}
		return protocolRequestCode;
	},


	renderCustomerScoringInfoFieldset: function () {
		const me = this,
			vm = me.getViewModel();

		const customerScoringInfoFieldset = this.lookupReference('customerScoringInfoFieldset'),
			customerScoringItemList = vm.get('customerScoringInfo.customerScoringItemList'),
			customerScoringLevelList = vm.get('customerScoringInfo.customerScoringLevelList');

		const scoringInfoFieldsetItems = [
			{
				items: [
					{
						xtype: 'bcDisplayField',
						padding: '10 0 0 0',
						bind: {
							fieldLabel: '{customerScoringInfo.totalCustomerScoringItem.label}',
							value: '{customerScoringInfo.totalCustomerScoringItem.volume}',
						},
						renderer: BC.utils.NumberUtils.renderer('0 ' + PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.volume.CARS + '='),
						labelStyle: 'font-weight: bold;',
						fieldStyle: 'text-align: right;',
						disabled: 'true',
					},
					{
						xtype: 'bcDisplayField',
						padding: '10 0 0 0',
						width: 100,
						bind: {
							value: '{customerScoringInfo.totalCustomerScoringItem.points}',
						},
						renderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL + ' ' + PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.volume.POINTS),
						disabled: 'true',
						fieldStyle: 'font-weight: bold; text-align: right;'
					},
				]
			},
		];

		customerScoringItemList.forEach((item) => {
			const newItem = {
				items: [
					{
						xtype: 'bcDisplayField',
						fieldLabel: item.label,
						labelStyle: 'padding-left: 8px !important;',
						fieldStyle: 'text-align: right;',
						value: item.volume,

						renderer: BC.utils.NumberUtils.renderer('0 ' + PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.volume.CARS + '='),
						disabled: 'true',
					},
					{
						xtype: 'bcDisplayField',
						width: 100,
						value: item.points,
						renderer: BC.utils.NumberUtils.renderer(BC.utils.NumberUtils.formats.DECIMAL + ' ' + PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.volume.POINTS),
						disabled: 'true',
						fieldStyle: 'text-align: right;',
					},
				]
			};
			scoringInfoFieldsetItems.push(newItem);
		});


		scoringInfoFieldsetItems.push(
			{
				xtype: 'bcDisplayField',
				padding: '20 0 0 0',
				labelWidth: 230,
				fieldLabel: PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.fieldLabel.RELATED_SOLICITATION,
				value: me.generateProtocolRequestLink(),
			},
			{
				xtype: 'bcDisplayField',
				labelWidth: 230,
				fieldLabel: PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.fieldLabel.BRAND,
				renderer: BC.utils.CommonUtils.keyValueItemRenderer(),
				bind: {
					value: '{customerScoringInfo.protocolRequestMandant}',
				},
			},
			{
				xtype: 'bcDisplayField',
				labelWidth: 230,
				padding: '0 0 20 0',
				fieldLabel: PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.fieldLabel.LAST_CHANGE_USER,
				bind: {
					value: '{customerScoringInfo.protocolRequestChangedByUserName}',
				},
			}
		);

		scoringInfoFieldsetItems.push({
			xtype: 'bcDisplayField',
			fieldLabel: PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfoController.bcDisplayField.fieldLabel.CORRESPONDING_GRID_LEVELS,
			labelWidth: 350,
			labelStyle: 'font-weight: bold;',
		});

		customerScoringLevelList.forEach((item) => {
			const newItem = {
				items: [
					{
						xtype: 'bcDisplayField',
						width: 400,
						labelWidth: 330,
						fieldLabel: item.mandant.text,
						value: item.scoringLevel,
						fieldStyle: 'font-weight: bold;'
					}
				]
			};
			scoringInfoFieldsetItems.push(newItem);
		});

		customerScoringInfoFieldset.add(
			{
				defaults: {
					xtype: 'container',
					layout: {
						type: 'hbox',
						align: 'stretch'
					},
					defaults: {
						minValue: 0,
						labelWidth: 200,
						width: 300,
					}
				},
				items: scoringInfoFieldsetItems
			}
		);
	},
});