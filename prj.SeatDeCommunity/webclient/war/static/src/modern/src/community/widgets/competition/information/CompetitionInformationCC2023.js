/**
 * TOP VERKÄUFER 2023 CUPRA competititon Information
 *
 * @author bretislav.kindl
 * @since 01.02.2023
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationCC2023', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationCC2023',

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

	title: 'TOP VERKÄUFER 2023 CUPRA',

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
							me.lookupController().redirectTo(SDSC.EnumMetadata.view.ViewType.constants.SALE_REGISTRATION_LIST.routeName, true);
						}) + '</span>', 'test', true);
			}
		}
	},

	items: [
		{
			width: 280,
			cls: 'default-padding',
			items: [{
				cls: 'top-verkaufer-2023-image',
				width: 262,
				height: 514
			}]
		},
		{
			xtype: 'container',
			flex: 1,
			cls: 'top-verkaufer-2023-text, default-margin',
			items: [
				{
					cls: 'top-verkaufer-2023-text',
					html: '<span class ="text-dark-grey" style="font-size: 16px;">VERKÄUFERCLUB 2023 – HIER WIRD DEINE VERKAUFSLEISTUNG BELOHNT</span>' + '<br><br>'  +
						'<b>Challenge yourself – Werde TOP Verkäufer:in 2023.</b>' + '<br>' + '<br>' +
						'Jeden Tag dein Bestes zu geben, das ist eine Herausforderung, der du dich als ' +
						'Verkäufer:in mit Leidenschaft stellst. Mit dieser Einstellung kannst du es bis ganz' +
						' nach oben schaffen – bei den Wettbewerben SEAT TOP Verkäufer:in 2023 und ' +
						'CUPRA TOP Verkäufer:in 2023.' + '<br>' + '<br>' +
						'Erstmals nach Marken unterteilt, sammelst du bis zum 31.12.2023 für jeden deiner' +
						' gemeldeten Kundenaufträge Punkte – um am Ende eine:r der TOP 50 ' +
						'Verkäufer:innen Einzelkunden oder der TOP 10 Verkäufer:innen Großkunden von ' +
						'SEAT bzw. CUPRA zu werden. <br> <br>' +
						'<b>Daten</b><br> <br>'+
						'Wettbewerbszeitraum: Kundenaufträge vom 01.01. – 31.12.2023<br>' +
						'Meldung im VerkäuferClub bis 10.01.2024<br> <br>' +
						'Da der Wettbewerb rückwirkend ab dem 01.01.2023 startet, ist die 40-Tage-Regel für' +
						' die Meldung der Fahrzeuge bis zum <b>08.02.2023</b> ausgesetzt. Diese müssen lediglich' +
						' wie gewohnt im VerkäuferClub bestätigt werden. Anschließend ist die 40-Tage-Regel' +
						' wieder gültig. <br> <br>'+
						'<b>RegeIn</b><br> <br>'+
						'In den Wettbewerben zählen die Verkaufsmeldungen aller Carlines. Die' +
						' Wertungspunkte ergeben sich aus der UPE. Pro volle 1.000 Euro netto gibt es 1' +
						' Punkt (z.B. UPE 37.220 Euro = 37 Punkte). Alle Teilnehmer der Wettbewerbe sind' +
						' aufgeteilt in jeweils 5 Wertungsgruppen. Davon 4 für Verkäufer Einzelkunden.' +
						' Verkäufer Großkunden bilden eine eigene Gruppe. Die Gruppeneinteilung der' +
						' Verkäufer Einzelkunden orientiert sich an der SEAT bzw. der CUPRA Index-' +
						'Einstufung des jeweiligen Autohauses gemäß Leistungsbonus.' +
						'<br> <br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2023-text',
					layout: {
						type: 'hbox',
						align: 'top'
					},
					flex: 1,
					items: [
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2023-text',
							html: '<span class ="text-dark-grey">SEAT</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Vk Einzelkunden </span>' + '<br>' +
								'Gruppe S – 7' + '<br>' +
								'Gruppe M1 – 20' + '<br>' +
								'Gruppe M2 – 16' + '<br>' +
								'Gruppe L – 7' + '<br> <br>' +
								'Vk GK – 10' + '<br>' +
								'</div>'
						},
						{
							flex: 1,
							style: 'text-align: center;',
							cls: 'top-verkaufer-2023-text',
							html: '<span class ="text-dark-grey">CUPRA</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Vk Einzelkunden </span>' + '<br>' +
								'Gruppe S – 10' + '<br>' +
								'Gruppe M1 – 20' + '<br>' +
								'Gruppe M2 – 13' + '<br>' +
								'Gruppe L – 7' + '<br> <br>' +
								'Vk GK – 10' + '<br>' +
								'</div>'
						}
					]
				},
				{
					cls: 'top-verkaufer-2023-text',
					html: '<br>' + '<b> Kundenkategorien <b>' + '<br>' + '<br>'
				},
				{
					xtype: 'container',
					cls: 'top-verkaufer-2023-text',
					layout: {
						type: 'hbox'
					},
					flex: 1,
					items: [
						{
							xtype: 'component',
							style: {
								'border-right': '1px solid #a6a6a6',
								'margin-right': '25px'
							},
							cls: 'top-verkaufer-2023-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Einzelkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Private Einzelkunden </span>' + '<br>' +
								'PRIVAT' + '<br>' +
								'EKA_PRIVAT' + '<br>' +
								'SA1000' + '<br>' +
								'SA8100' + '<br>' +
								'SA3000' + '<br>' +
								'SA7000' + '<br>' +
								'EKA_SA1000' + '<br>' +
								'EKA_SA3000' + '<br>' +
								'EKA_SA7000' + '<br>' +
								'EKA_SA8100' + '<br>' +
								'EKA_ON_PRIVAT' + '<br> <br>' +
								'<span class ="text-dark-grey">Gewerbliche Einzelkunden </span>' + '<br>' +
								'GK9000 (max. 5 Fahrzeuge pro Verkäufer und Kunde)' + '<br>' +
								'EKA_GK9000' + '<br>' +
								'</div>'
						},
						{
							xtype: 'component',
							cls: 'top-verkaufer-2023-text',
							flex: 1,
							html: '<span class ="text-dark-grey">Verkäufer Großkunden:</span> <br> <br>' +
								'<div style="padding-left: 15px">' +
								'<span class ="text-dark-grey">Großkunden Agentur </span>' + '<br>' +
								'GKSERVICEP' + '<br>' +
								'GK9000' + '<br>' +
								'EKA_GK9000' + '<br>' +
								'EKA_GKSERVICEP' + '<br> <br>' +
								'<span class ="text-dark-grey"> Gewerbliche Einzelkunden </span>' + '<br>' +
								'AGKKONZERN' + '<br>' +
								'AGKFAHRSCHULE' + '<br>' +
								'AGKTAXI' + '<br>' +
								'AGKPFLEGE' + '<br>' +
								'AGKBEHOERDE' + '<br>' +
								'AGKRETTUNG' + '<br>'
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
					cls: 'top-verkaufer-2023-text'
				}
			]
		}
	]
});
