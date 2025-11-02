/**
 * Snow Experience 2019 competititon Information
 *
 * @author adam.dressler
 * @since 30.09.2019
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationSSE2019', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationSSE2019',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	title: '#CUPRASNOW2020',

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
			cls: 'slider-img sse-2019-logo'
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: '<b>' + 'Der Wettbewerb' + '</b>' + '<br> <br>' +

				'Was wäre das 10-jährige Jubiläum des SEAT VerkäuferClubs ohne einen Wettbewerb? Unter ' +
				'dem Motto #CUPRASNOW2020 läuft vom 04.11. – 31.12.2019 der Wettbewerb, bei dem ihr ' +
				'mit jedem verkauften CUPRA Modell Punkte sammelt. Die Gewinner schicken wir aber nicht ' +
				'in die Wüste, sondern in den Schnee zur SEAT Snow Experience 2020. Auf jeden Fall sollten ' +
				'sich alle, die gewinnen wollen, warm anziehen – die SEAT Snow Experience ist eine der ' +
				'beliebtesten Reisen im SEAT VerkäuferClub. Zu gewinnen gibt es insgesamt 4 Plätze über das ' +
				'Wettbewerbs-Ranking und 3 zusätzlich an der Slot Machine, direkt im Anschluss an den Wettbewerb.' +

				'<br> <br> <br> Wettbewerbszeitraum: Kundenaufträge vom 04.11. – 31.12.2019 <br>' +
				'Meldung in Nadin: 04.11. – 31.12.2019 <br>' +
				'Meldung im SEAT VerkäuferClub: 04.11. – 03.01.2020 <br>' +

				'<br> <br> <b> Die Regeln </b>' + '<br> <br>' +
				'Im Wettbewerb zählen allein die Verkaufsmeldungen für die wertungsberechtigten Carlines  ' +
				'(s. unten), die Wertungspunkte ergeben sich aus der UPE, pro volle 1.000 Euro netto gibt es ' +
				'1 Punkt (z.B. UPE 19.500 Euro = 19 Punkte). Um an der Slot Machine spielen zu können, gibt ' +
				'es 1 Coin pro Auftragseingang.'

				+ '<br>' + '<br>' +

				'Alle Teilnehmer des Wettbewerbs sind aufgeteilt in 5 Wertungsgruppen, 4 für Verkäufer ' +
				'Einzelkunden, Verkäufer Großkunden bilden eine eigene Gruppe. Die Gruppeneinteilung der ' +
				'Verkäufer Einzelkunden orientiert sich an der Index-Einstufung des jeweiligen Autohauses ' +
				'gemäß Leistungsbonus.'

				+ '<br>' + '<br>' +
				'<b>' + 'Wertungsberechtigte Carlines' + '</b>' + '<br>' +
				'CUPRA Ateca' + '<br>' +
				'SEAT Leon CUPRA / Sportstourer' + '<br>'

				+ '<br>' +
				'<b>' + 'Die Kundenkategorien' + '</b>' + '<br>' +
				'Für den Wettbewerb zählen die Kundenaufträge vom 04.11.–31.12.2019 für folgende Kundenkategorien:' + '<br>'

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
						'PRIVAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Private Sonderabnehmer </span>' + '<br>' +
						'SA3000' + '<br>' +
						'SA7000' + '<br>' +
						'SA8100' + '<br> <br>' +
						'<span class ="text-dark-grey"> Vorführwagen Abverkauf </span>' + '<br>' +
						'DEMOCAR' + '<br>' +
						'HDLAKTIO' + '<br>' +
						'EASYO'
						+ '</div>'
				},
				{
					flex: 1,
					cls: 'competition-cupra-ateca-2019',
					html: ' <span class ="text-dark-grey">Verkäufer Großkunden: </span>' + '<br> <br>' +
						'<div style="padding-left: 25px;">' +
						'<span class ="text-dark-grey"> Neufahrzeuge Großkunden mit GK-Vertrag: </span>' + '<br>' +
						'GKKONZ' + '<br>' +
						'GKSEAT' + '<br> <br>' +
						'<span class ="text-dark-grey"> Neufahrzeuge Small Fleet </span>' + '<br>' +
						'GK9000' + '<br> <br>' +
						'<span class ="text-dark-grey"> Gewerbliche Sonderabnehmer </span>' + '<br>' +
						'GKBEHOER' + '<br>' +
						'GKFAHRS' + '<br>' +
						'GKKIRCHE' + '<br>' +
						'GKPFLEGE' + '<br>' +
						'GKTAXI'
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
			cls: 'sse-2019-text'
		}
	]

});