/**
 *
 * @author adam.dressler
 * @since 31.01.2019
 */
Ext.define('SDSC.community.widgets.member.RejectAgreementDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.sdscRejectAgreementDialog',

	requires: [
		'BC.field.Checkbox',
		'BC.utils.RequestUtils',
		'Ext.layout.VBox',
		'SDSC.i18n'
	],

	viewModel: {
		data: {
			termOfConditionsRejected: false
		}
	},

	singleton: true,

	title: SDSC.i18n.text.ACHTUNG_,

	layout: 'vbox',
	cls: 'reject-agreement-dialog',

	width: 900,
	padding: 18,

	buttons: [
		{
			xtype: 'button',
			text: SDSC.i18n.text.OK,
			ui: 'action round',
			disabled: true,
			bind: {
				disabled: '{!termOfConditionsRejected}'
			},
			handler: function () {
				BC.utils.RequestUtils
					.ajax({
						url: 'participation/rejectTermOfConditions.json'
					})
					.then(function (result) {
						if (result.success) {
							location.reload();
						} else {
							// view.setLoading(false);
						}
					})
					// .always(view.setLoading.bind(view, false))
					.done();
			}
		},
		{
			xtype: 'button',
			text: SDSC.i18n.text.ABBRECHEN,
			ui: 'grey round',
			cls: 'default-button-margin-left',
			handler: function () {
				SDSC.community.widgets.member.RejectAgreementDialog.hide();
			}
		}
	],

	items: [
		{
			html: SDSC.i18n.text.SIND_SIE_SICHER__DASS_SIE_AUS_DEM_SEAT_VERKAUFERCLUB_AUSTRETEN_WOLLEN_
		},
		{
			height: 10
		},
		{
			html: SDSC.i18n.text.ALS__AUSGETRETEN__GEKENNZEICHNETE_BENUTZER_WERDEN_UBERALL_IN_DER_ANWENDUNG_ALS__EHEMALIGES_MITGLIED__ANGEZEIGT__FOLGENDE_DATEN_WERDEN_IN_DER_DATENBANK_GELOSCHT__PROFILBILD__PROFILDATEN__SIGNATUR__INFORMATION_ZUR_E_MAIL_BENACHRICHTIGUNG__IN_GALERIEN_HOCHGELADENE_MEDIEN__DIE_LOSCHUNG_ALLER_WEITEREN_DATEN_ERFOLGT_10_JAHRE_NACH_AUSSCHEIDEN_
		},
		{
			height: 10
		},
		{
			html: SDSC.i18n.text.BEI_ABMELDUNG_AUS_DEM_SEAT_VERKAUFERCLUB_VERFALLEN_DIE_IN_ALLEN_WETTBEWERBEN_GESAMMELTEN_UND_NICHT_EINGELOSTEN_PUNKTE__COINS_UND_STATUS_
		},
		{
			height: 10
		},
		{
			xtype: 'bcCheckBox',
			boxLabel: SDSC.i18n.text.JA__ICH_HABE_VERSTANDEN_UND_MOCHTE_UNWIDERRUFLICH_AUS_DEM_SEAT_VERKAUFERCLUB_AUSTRETEN_,
			bind: {
				checked: '{termOfConditionsRejected}'
			}
		}
	]
});
