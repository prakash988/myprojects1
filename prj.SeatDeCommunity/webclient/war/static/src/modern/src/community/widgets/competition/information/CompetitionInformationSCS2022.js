/**
 * Snow Experience 2022 competititon Information
 *
 * @author adam.dressler
 * @since 30.09.2019
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationSCS2022', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationSCS2022',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	title: 'CUPRA SUMMIT 2022',

	layout: {
		type: 'vbox',
		align: 'stretch'
	},

	viewModel: {
		data: {
			linkHidden: true
		}
	},

	cls: 'sdsc-competition-info',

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
			xtype: 'container',
			cls: 'slider-img scs-2022-logo'
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: '<b>' + 'Der Wettbewerb' + '</b>' + '<br> <br>' +

				'Bereit für die erste Challenge des Jahres? Werdet Teil der CUPRA Summit 2022. ' +
				'Vom 11. – 13.03. Auf Schloss Elmau. Am Fuß des Wettersteingebirges. '

				+ '<br>' + '<br>' +

				'Wie sieht der Weg dahin aus? Sammelt die nötigen Punkte rückwirkend vom 10.01. – ' +
				'28.02.2022. Beim Verkauf folgender Fahrzeuge: CUPRA Formentor TSI (150 PS), ' +
				'der CUPRA Formentor TDI und der neue CUPRA Born. Gebt alles. Und gewinnt ' +
				'einen von 21 Plätzen in 5 Wertungsgruppen. Für die CUPRA Summit 2022. GO. ' +
				'CHALLENGE.' +

				'<br> <br> <br> Wettbewerbszeitraum: Kundenaufträge vom 10.01. – 28.02.2022 <br>' +
				'Meldung in NADIN: 10.01. – 28.02.2022 <br>' +
				'Meldung im VerkäuferClub: 10.01. – 28.02.2022 <br>' +

				'<br> <br> <b> Wichtig: Aufgrund der aktuellen Situation findet die CUPRA Summit 2022 als ' +
				'2G Plus-Veranstaltung statt. Und in Abhängigkeit von den aktuellen ' +
				'Inzidenzen. </b>' +

				'<br> <br> <b> Die Regeln </b>' + '<br> <br>' +
				'Im Wettbewerb zählen allein die Verkaufsmeldungen für die wertungsberechtigten ' +
				'Carlines (siehe unten). Die Wertungspunkte ergeben sich aus der UPE, pro volle ' +
				'1.000 Euro netto gibt es 1 Punkt (z.B. UPE 37.200 Euro = 37 Punkte). Alle ' +
				'Teilnehmer des Wettbewerbs sind aufgeteilt in 5 Wertungsgruppen. Davon 4 für ' +
				'Verkäufer Einzelkunden. Verkäufer Großkunden bilden eine eigene Gruppe. Die ' +
				'Gruppeneinteilung der Verkäufer Einzelkunden orientiert sich an der CUPRA Index-' +
				'Einstufung des jeweiligen Autohauses gemäß Leistungsbonus.'

				+ '<br>' + '<br>' +
				'<b>' + 'Wertungsgruppen' + '</b>' + '<br>' +
				'Verkäufer Einzelkunden' + '<br>' +
				'Gruppe 1 (S) = 3 Plätze' + '<br>' +
				'Gruppe 2 (M1) = 6 Plätze' + '<br>' +
				'Gruppe 3 (M2) = 6 Plätze' + '<br>' +
				'Gruppe 4 (L) = 3 Plätze' + '<br>' +
				'<br>' +
				'Verkäufer Großkunden' + '<br>' +
				'Gruppe 5 = 3 Plätze' + '<br>'

				+ '<br>' + '<br>' +
				'<b>' + 'Wertungsberechtigte Carlines' + '</b>' + '<br>' +
				'CUPRA Formentor TSI (150 PS)' + '<br>' +
				'CUPRA Formentor TDI' + '<br>' +
				'CUPRA Born' + '<br>'

				+ '<br>' +
				'<b>' + 'Die Kundenkategorien' + '</b>' + '<br>' +
				'Für den Wettbewerb zählen die Kundenaufträge vom 10.01.– 28.02.2022. Für folgende Kundenkategorien:' + '<br>'

				+ '<br>'
		},
		{
			xtype: 'container',
			layout: 'hbox',
			cls: 'competition-cupra-ateca-2019',
			items: [
				{
					flex: 1,
					padding: '0, 30, 0 30',
					cls: 'competition-cupra-ateca-2019',
					style: {
						'border-right': '1px solid #a6a6a6',
						'margin-right': '25px'
					},
					html: '<span class ="text-dark-grey"> Verkäufer Einzelkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;" >' +
						'<span class ="text-dark-grey"> Private Endkunden </span>' + '<br>' +
						'PRIVAT' + '<br>' +
						'EKA_PRIVAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Gewerbliche Einzelkunden ohne GK-Vertrag </span>' + '<br>' +
						'GK9000' + '<br>' +
						'EKA_GK9000' + '<br> <br>' +
						'<span class ="text-dark-grey"> Private Sonderabnehmer </span>' + '<br>' +
						'SA3000' + '<br>' +
						'SA7000' + '<br>' +
						'SA8100' + '<br>' +
						'SA1000' + '<br>' +
						'EKA_SA8100' + '<br>' +
						'EKA_SA3000' + '<br>' +
						'EKA_SA7000' + '<br>' +
						'EKA_SA1000'
						+ '</div>'
				},
				{
					flex: 1,
					cls: 'competition-cupra-ateca-2019',
					html: ' <span class ="text-dark-grey">Verkäufer Großkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;">' +
						'<span class ="text-dark-grey"> Neufahrzeuge Großkunden mit GK-Vertrag </span>' + '<br>' +
						'AGKKONZERN' + '<br> <br>' +
						'<span class ="text-dark-grey"> Gewerbliche Sonderabnehmer </span>' + '<br>' +
						'AGKFAHRSCHULE' + '<br>' +
						'AGKPFLEGE' + '<br>' +
						'AGKBEHOERDE' + '<br>' +
						'AGKRETTUNG' + '<br>' +
						'AGKTAXI'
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
			padding: '0 0 30 30',
			cls: 'scs-2022-text'
		}
	]

});