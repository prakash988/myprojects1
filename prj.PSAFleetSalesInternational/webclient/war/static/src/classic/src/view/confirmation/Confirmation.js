/**
 * Email confirmation dialog
 *
 * @author adam.dressler
 * @since 12.03.2018
 */
Ext.define('PSAFS.view.confirmation.Confirmation', {
	extend: 'Ext.container.Container',
	alias: 'widget.psafsConfirmation',

	requires: [
		'Ext.button.Button',
		'Ext.container.Container',
		'Ext.layout.container.HBox',
		'Ext.layout.container.VBox',
		'Ext.panel.Panel',
		'Ext.plugin.Viewport',
		'PSAFS.i18n',
		'PSAFS.utils.MandantUtils'
	],

	listeners: {
		beforeRender: function () {
			console.log('co0nfirmation.extjs6');

			Ext.get('loading').fadeOut({
				duration: 100
			});
		}
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-background-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),

	plugins: ['viewport'],

	viewModel: {
		data: {
			mandantContext: ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)
		}
	},

	items: [
		{
			xtype: 'container',
			layout: 'hbox',
			region: 'north',
			maxHeight: 150,
			margin: '20 20 0 20',
			cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-header-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),
			defaults: {
				xtype: 'container'
			},
			items: [
				{
					width: 90,
					height: 90,
					margin: '2 0 0 15',
					cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-header-logo-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0))
				},
				{
					width: 640,
					height: 80,
					margin: '2 0 0 15',
					cls: PSAFS.utils.MandantUtils.getMandantUI('confirm-title-text-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0))
				}
			]
		},
		{
			xtype: 'panel',
			region: 'center',
			margin: '0 20 20 20',
			padding: '30 30 0 30',
			cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-body-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),
			flex: 1,
			defaults: {
				xtype: 'container'
			},
			layout: {
				type: 'vbox',
				align: 'stretch'
			},
			items: [
				{
					flex: 1,
					cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-text-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)) + ' '
						+ PSAFS.utils.MandantUtils.getMandantUI('confirmation-body-content-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),
					html: function () {
						var mandant = (((BC || {}).User || {}).mandant || {}).id || '',
							localizationKey = BC.Locale.language + '_' + BC.Locale.country + '_' + mandant[0];

						return BC.confirmation && BC.confirmation.isInvalid
							? PSAFS.i18n.keys.customer.error.OPTINLINKINVALID[localizationKey] : BC.confirmation && BC.confirmation.isDenial
								? PSAFS.i18n.keys.customer.text.EMAILLINKDENIAL[localizationKey]
								: PSAFS.i18n.keys.customer.text.EMAILLINKACCEPT[localizationKey]
					}()
				},
				{
					height: 70,
					minHeight: 70,
					cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-body-content-footer-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),
					layout: {
						type: 'hbox',
						align: 'middle'
					},
					items: [
						{
							flex: 1,
							cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-text-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),
							html: function () {
								var mandant = (((BC || {}).User || {}).mandant || {}).id || '',
									localizationKey = BC.Locale.language + '_' + BC.Locale.country + '_' + mandant[0],
									text = PSAFS.i18n.keys.customer.text.EMAILLINKFOOTERINFO[localizationKey],

									color = "<span cls = 'phone-number'>";

								return '<div> ' + Ext.String.format(text, color, '</span>') + '</div>'
							}()
						},
						{
							xtype: 'button',
							height: 35,
							text: PSAFS.i18n.text.customer.text.IMPRINT,
							highlight: true,
							test: 'test',
							hidden: ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0) === 'D',
							handler: function () {
								var mandant = (((BC || {}).User || {}).mandant || {}).id || '',
									localizationKey = BC.Locale.language + '_' + BC.Locale.country + '_' + mandant[0],
									title = PSAFS.i18n.keys.customer.text.IMPRINT[localizationKey],
									text = PSAFS.i18n.keys.customer.text.IMPRINTMESSAGE[localizationKey];

								Ext.Msg.alert(title, '<span style=\'line-height:18px;\'>' + text + '</span>');
							}
						},
						{
							hidden: ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0) !== 'D',
							cls: PSAFS.utils.MandantUtils.getMandantUI('confirmation-link-', ((((BC || {}).User || {}).mandant || {}).id || '').charAt(0)),
							html: '<a href="https://www.dsautomobiles.de/impressum.html#">IMPRESSUM</a>'
						}
					]
				}
			]
		}
	]
});