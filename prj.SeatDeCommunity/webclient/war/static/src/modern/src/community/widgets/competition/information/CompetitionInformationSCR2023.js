/**
 * Snow Experience 2022 competititon Information
 *
 * @author adam.dressler
 * @since 30.09.2019
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationSCR2023', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationSCR2023',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	title: 'CUPRA EXPERIENCE2023',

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
			cls: 'slider-img scr-2023-logo'
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: '<b>Der Wettbewerb</b><br>' +
				'<br>' +
				'CUPRA ist Racing. Competition. Die CUPRA Experience 2023 verbindet beide Welten. Und belohnt die Besten von euch. Mit Racing Experience hautnah.</br>' +
				'Adrenalin. Leidenschaft.<br>' +
				'GO. CHALLENGE YOURSELF. <br>' +
				'<br>' +
				'Wettbewerbszeitraum: Kundenaufträge vom 01.03.2023 – 31.05.2023<br>' +
				'Meldung in Nadin: 01.03.2023 – 31.05.2023<br>' +
				'Meldung der Fahrzeuge im VerkäuferClub: 01.03. – 03.06.2023<br><br>' +
				'<b>Die Regeln – Verkäufer Einzelkunden</b><br>' +
				'<br>' +
				'Euer Weg dahin: Sammelt die nötigen Punkte rückwirkend. Vom 01.03.2023 bis 31.05.2023. Im Wettbewerb zählen allein die Verkaufsmeldungen für die wertungsberechtigten Carlines – also alle CUPRA Fahrzeuge. Die Wertungspunkte ergeben sich aus der UPE. Pro volle 1.000 Euro netto gibt es 1 Punkt (z.B. UPE 37.220 Euro = 37 Punkte). Alle Teilnehmer des Wettbewerbs sind aufgeteilt in 4 Wertungsgruppen der Kategorie Verkäufer Einzelkunden. Die Gruppeneinteilung orientiert sich an der CUPRA Index-Einstufung des jeweiligen Autohauses gemäß Leistungsbonus.<br>' +
				'<br>' +
				'<b>Wertungsgruppen – Verkäufer Einzelkunden</b><br>' +
				'<br>' +
				'Gruppe S (Index: 0 – 64) = 4 Plätze<br>' +
				'Gruppe M1 (Index: 65 – 129) = 9 Plätze<br>' +
				'Gruppe M2 (Index: 130 – 258) = 5 Plätze<br>' +
				'Gruppe L (Index: > 259) = 3 Plätze<br>' +
				'<br>' +
				'<b>Die Regeln – Verkäufer Großkunden</b><br>' +
				'<br>' +
				'Teilnehmen können ausschließlich Großkunden (GK) Verkäufer, die zum Aktionszeitraum einen gültigen Großkundenleistungszentren-Vertrag haben und deren CUPRA GK-Prognose (final) im LB-Planer >=20 ist. Im Wettbewerb zählen allein die Verkaufsmeldungen für die wertungsberechtigten Carlines – also alle CUPRA Fahrzeuge. Vom 01.03.2023 bis 31.05.2023. Die Wertungspunkte ergeben sich aus der UPE. Pro volle 1.000 Euro netto gibt es 1 Punkt (z.B. UPE 37.220 Euro = 37 Punkte) – ausgenommen der CUPRA Formentor, hier gibt es pro volle 1.000 Euro 2 Punkte. Teilnehmer sind aufgeteilt in 3 Wertungsgruppen der Kategorie Verkäufer Großkunden.<br>' +
				'<br>' +
				'<b>Wertungsgruppen – Verkäufer Großkunden</b><br>' +
				'<br>' +
				'Gruppe S (Index: 20 – 50) = 1 Platz<br>' +
				'Gruppe M (Index: 51 – 150) = 2 Plätze<br>' +
				'Gruppe L (Index: > 150) = 2 Plätze<br>' +
				'<br>' +
				'<b>Wertungsberechtigte Carlines</b><br>' +
				'Alle CUPRA Fahrzeuge<br>' +
				'<br>' +
				'<b>Die Kundenkategorien</b><br>' +
				'Für den Wettbewerb zählen die Kundenaufträge vom 01.03.2023 – 31.05.20223 für folgende Kundenkategorien:<br>' +
				'<br>'
		},
		{
			xtype: 'container',
			layout: 'hbox',
			cls: 'competition-cupra-ateca-2019',
			items: [
				{
					flex: 1,
					padding: '0, 30',
					cls: 'competition-cupra-ateca-2019',
					style: {
						'border-right': '1px solid #a6a6a6',
						'margin-right': '25px'
					},
					html: '<span class ="text-dark-grey"> Verkäufer Einzelkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;" >' +
						'<span class ="text-dark-grey"> Private Einzelkunden </span>' + '<br>' +
						'PRIVAT' + '<br>' +
						'EKA_PRIVAT' + '<br>' +
						'SA1000' + '<br>' +
						'SA3000' + '<br>' +
						'SA7000' + '<br>' +
						'SA8100' + '<br>' +
						'EKA_SA1000' + '<br>' +
						'EKA_SA3000' + '<br>' +
						'EKA_SA7000' + '<br>' +
						'EKA_SA8100' + '<br>' +
						'EKA_ON_PRIVAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Gewerbliche Einzelkunden </span>' + '<br>' +
						'GK9000 (max. 5 Fahrzeuge pro Verkäufer und Kunde)' + '<br>' +
						'EKA_GK9000' +
						'</div><br>'
				},
				{
					flex: 1,
					padding: '0, 30, 0 30',
					cls: 'competition-cupra-ateca-2019',
					html: '<span class ="text-dark-grey"> Verkäufer Großkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;" >' +
						'<span class ="text-dark-grey"> Großkunden Agentur </span>' + '<br>' +
						'AGKKONZERN' + '<br>' +
						'AGKFAHRSCHULE' + '<br>' +
						'AGKTAXI' + '<br>' +
						'AGKPFLEGE' + '<br>' +
						'AGKBEHOERDE' + '<br>' +
						'AGKRETTUNG' +
						'</div>'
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
			cls: 'scr-2023-text'
		}
	]

});