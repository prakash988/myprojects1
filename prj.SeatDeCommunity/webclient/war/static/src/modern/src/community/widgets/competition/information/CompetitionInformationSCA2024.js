/**
 * 2024 competititon Information
 *
 * @author bretislav.kindl
 * @since 16.04.2024
 */
Ext.define('SDSC.community.widgets.competition.information.CompetitionInformationSCA2024', {
	extend: 'Ext.Panel',
	alias: 'widget.sdscCompetitionInformationSCA2024',

	requires: [
		'BC.EnumMetadata',
		'BC.utils.LinkUtils',
		'Ext.layout.HBox',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	title: 'CUPRA Challenge 24',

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
			cls: 'slider-img sca-2024-logo'
		},
		{
			cls: 'competition-cupra-ateca-2019',
			padding: '20, 30, 0 30',
			html: '<b>Be. One of the best.</b><br>' +
				'<br>' +
				'<b>CUPRA VerkäuferClub Challenge 2024</b><br>' +
				'<br>' +
				'Deine Leidenschaft ist das Verkaufen. Dein Antrieb ist es, jeden Tag mehr aus deinen Fähigkeiten zu machen. Dein Ziel, immer zu den Besten zu gehören. Das sind Eigenschaften, mit denen du weit kommen kannst – bei der CUPRA VerkäuferClub Challenge 2024.<br>' +
				'<br>' +
				'Sammele rückwirkend vom 01.04.2024 bis zum 30.06.2024 für jeden deiner gemeldeten Kundenaufträge Punkte und sichere deinem Autohaus am Ende eine Top-Platzierung – und die Teilnahme an einem Event, das jeden Aufwand wert ist. Details hierzu folgen.<br><br>' +

				'<b>Daten</b><br>' +
				'Wettbewerbszeitraum: Kundenaufträge vom 01.04.2024 – 30.06.2024<br>' +
				'Meldung NADIN: 01.04.2024 – 30.06.2024<br>' +
				'Meldung der Fahrzeuge im VerkäuferClub bis 03.07.2024<br>' +
				'<br>' +

				'<b>Regeln</b><br>' +
				'Wertungsberechtigt sind alle CUPRA Fahrzeuge mit Ausnahme der neuen CUPRA Modelle, die in diesem Jahr eingeführt werden. Für volle 1000 EUR netto UPE gibt es jeweils 1 Punkt (z.B. UPE 40.140 EUR = 40 Punkte). Die Punkte beim Verkauf des CUPRA Born zählen hierbei doppelt (z.B. UPE 40.150 EUR = 80 Punkte). Da der Wettbewerb rückwirkend startet, ist die 40-Tage-Meldefrist bei diesem Wettbewerb ausgesetzt.' +
				'<br> <br>' +
				'Bei den <b>Vk Einzelkunden</b> werden die Besten belohnt. Die Plätze verteilen sich basierend auf der CUPRA Index-Einstufung gemäß Leistungsbonus. Über die genaue Verteilung informieren wir dich separat.' +
				'<br> <br>' +
				'Die <b>Vk Großkunden</b> bilden eine eigene Gruppe, in der ebenfalls die Besten ausgezeichnet werden.' +
				'<br> <br>' +
				'Systembedingt müssen wir pro Gruppe mindestens einen Platz hinterlegen und das jeweils erste Autohaus pro Gruppe ist grau gekennzeichnet.' +
				'Die genaue Anzahl wird jedoch angepasst, sobald uns die finalen Informationen vorliegen.' +
				'<br> <br>' +
				'<b>Kundenkategorien</b>' +
				'<br> <br>'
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
						'GK9000 (max. 5 Fahrzeuge pro Verkäufer:in und Kund:in)' + '<br>' +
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
			cls: 'sca-2024-text'
		}
	]

});