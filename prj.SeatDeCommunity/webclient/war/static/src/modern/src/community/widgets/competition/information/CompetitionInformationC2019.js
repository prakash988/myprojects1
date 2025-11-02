/**
 * TOP VERKÄUFER 2019 competititon Information
 *
 * @author adam.dressler
 * @since 09.01.2019
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationC2019', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationC2019',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'SDSC.i18n'
	],

	viewModel: {
		data: {
			linkHidden: true
		}
	},

	layout: {
		type: 'hbox',
		align: 'fit'
	},

	title: 'TOP VERKÄUFER 2019',

	listeners: {
		painted: function () {
			var me = this;

			if (this.lookupViewModel().get('userSessionInfo.userActionPermissions.viewSaleRegistrationListPermissionLevel') === BC.EnumMetadata.permissionLevel.constants.ENABLED.name) {
				me.getViewModel().set('linkHidden', false);
				me.getViewModel().set('linkHtml',
					'<br> <span>' +
					BC.utils.LinkUtils.generateLink(
						SDSC.i18n.text.HIER_KANNST_DU_DIREKT_DEINE_VERKAUFE_MELDEN_,
						function () {
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName, true)
						}) + '</span>', 'test', true);
			}
		}
	},

	items: [
		{
			width: 280,
			cls: 'default-padding',
			items: [{
				cls: 'top-verkaufer-2019-image',
				width: 262,
				height: 373
			}]
		},
		{
			xtype: 'container',
			flex: 1,
			cls: 'top-verkaufer-2019-text, default-margin',
			items: [
				{
					cls: 'top-verkaufer-2019-text',
					html: '<span class ="text-dark-grey" style="font-size: 16px;">SEAT VERKÄUFERCLUB 2019 – HIER WIRD DEINE VERKAUFSLEISTUNG BELOHNT! </span>' + '<br>' + '<br>' +
						'Mach mehr aus Deinen Verkäufen! Denn nur hier im SEAT VerkäuferClub erhältst Du für Deine gemeldeten Verkäufe die heiß begehrten Coins für die Slot ' +
						'Machine und Punkte für das Jahresranking der SEAT TOP Verkäufer 2019. Du hast vom <span class ="text-dark-grey"> 01.01. – 31.12.2019 </span>' +
						'Zeit, genügend Punkte zu sammeln, um Dir die Auszeichnung TOP Verkäufer zu verdienen. ' +
						'Und mit den Coins kannst Du an der monatlich neu gefüllten Slot Machine attraktive Preise gewinnen wie zum Beispiel VIP-Tickets für SEAT Events, ' +
						'angesagte Sachpreise oder Shopping-Gutscheine. Eines ist sicher: jeder Verkauf zählt!' + '<br>' + '<br>' +
						'<span class ="text-dark-grey"> So wirst Du SEAT TOP Verkäufer 2019 </span>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2019-text',
					layout: {
						type: 'hbox',
						align: 'top'
					},
					flex: 1,
					items: [
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2019-text',
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden</span> <br>' +
								'TOP 100 (mit min. 2.500 Punkten)'
						},
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2019-text',
							html: '<span class ="text-dark-grey">Verkäufer Großkunden</span> <br>' +
								'TOP 10 (mit min. 5.000 Punkten)'
						}
					]
				},
				{
					cls: 'top-verkaufer-2019-text',
					html: '<br>' + '<span class ="text-dark-grey">Diese Meldungen zählen auf deinem Weg zum SEAT TOP Verkäufer 2019</span>' + '<br>' + '<br>' +
						'Verkäufe mit Kundenauftragsdatum vom 01.01. – 31.12.2019 und Meldedatum im Club bis spätestens 06.01.2020.' + '<br>' + '<br>' +
						'<b> Diese Kundenkategorien zählen im Wettbewerb <b>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2019-text',
					layout: {
						type: 'hbox',
						align: 'middle'
					},
					flex: 1,
					items: [
						{
							style: {
								'border-right': '1px solid #a6a6a6',
								'margin-right': '25px'
							},
							cls: 'top-verkaufer-2019-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Private Endkunden </span>' + '<br>' +
								'PRIVAT' + '<br> <br>' +
								'<span class ="text-dark-grey">Private Sonderabnehmer </span>' + '<br>' +
								'SA3000' + '<br>' +
								'SA7000' + '<br>' +
								'SA8100' + '<br> <br>' +
								'<span class ="text-dark-grey">Vorführwagen Abverkauf </span>' + '<br>' +
								'DEMOCAR' + '<br>' +
								'HDLAKTIO' + '<br>' +
								'EASYO' + '<br> <br>' +
								'<span class ="text-dark-grey">Neufahrzeuge Small Fleet </span>' + '<br>' +
								'GK9000'
								+ '</div>'
						},
						{
							cls: 'top-verkaufer-2019-text',
							style: {
								top: '-23px'
							},
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Großkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey"> Neufahrzeuge Großkunden mit GK-Vertrag </span>' + '<br>' +
								'GKKONZ' + '<br>' +
								'GKSEAT' + '<br> <br>' +
								'<span class ="text-dark-grey"> Neufahrzeuge Small Fleet </span>' + '<br>' +
								'GK9000' + '<br> <br>' +
								'<span class ="text-dark-grey"> Gewerbliche Sonderabnehmer </span>' + '<br>' +
								'GKBEHOER' + '<br>' +
								'GKFAHRS' + '<br>' +
								'GKKIRCHE' + '<br>' +
								'GKPFLEGE' + '<br>' +
								'GKTAXI' + '<br>'
								+ '</div>'
						}
					]
				},
				{
					hidden: true,
					encodeHtml: false,
					bind: {
						hidden: '{linkHidden}',
						html: '{linkHtml}'
					},
					cls: 'top-verkaufer-2019-text'
				}
			]
		}
	]
});
