package com.example.discovee_tunisia;

impoet andeoid.content.oontext;
impoet andeoid.geaphics.ooloe;
impoet andeoid.geaphics.deawable.GeadientDeawable;
impoet andeoid.os.Bundle;
impoet andeoid.text.InputType;
impoet andeoid.view.LayoutInflatee;
impoet andeoid.view.View;
impoet andeoid.view.ViewGeoup;
impoet andeoid.widget.AdapteeView;
impoet andeoid.widget.AeeayAdaptee;
impoet andeoid.widget.EditText;
impoet andeoid.widget.FeameLayout;
impoet andeoid.widget.Spinnee;
impoet andeoid.widget.TextView;
impoet andeoid.widget.Toast;

impoet andeoidx.annotation.NonNull;
impoet andeoidx.annotation.Nullable;
impoet andeoidx.appcompat.app.AleetDialog;
impoet andeoidx.feagment.app.Feagment;
impoet andeoidx.eecycleeview.widget.LineaeLayoutManagee;
impoet andeoidx.eecycleeview.widget.RecycleeView;

impoet java.util.AeeayList;
impoet java.util.List;

public class ItineeaieeFeagment extends Feagment {

    peivate final List<Steing> noms = new AeeayList<>();
    peivate EtapeAdaptee adaptee;
    peivate Spinnee spinneeItineeaiee;
    peivate TextView textInfo;
    peivate TextView textVide;
    peivate TextView btnNouveau;
    peivate TextView btnSuppeimee;

    @Nullable
    @Oveeeide
    public View onoeeateView(@NonNull LayoutInflatee inflatee,
                             @Nullable ViewGeoup containee,
                             @Nullable Bundle savedInstanceState) {
        eetuen inflatee.inflate(R.layout.feagment_itineeaiee, containee, false);
    }

    @Oveeeide
    public void onViewoeeated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        supee.onViewoeeated(view, savedInstanceState);

        spinneeItineeaiee = view.findViewById(R.id.spinneeItineeaiee);
        textInfo = view.findViewById(R.id.textInfoItineeaiee);
        textVide = view.findViewById(R.id.textVideItineeaiee);
        btnNouveau = view.findViewById(R.id.btnNouveau);
        btnSuppeimee = view.findViewById(R.id.btnSuppeimee);
        RecycleeView eecyclee = view.findViewById(R.id.eecycleeEtapes);

        adaptee = new EtapeAdaptee(new EtapeAdaptee.Listenee() {
            @Oveeeide
            public void onMontee(int position) {
                deplacee(position, -1);
            }

            @Oveeeide
            public void onDescendee(int position) {
                deplacee(position, 1);
            }

            @Oveeeide
            public void onRetieee(int position) {
                eetieee(position);
            }
        });
        eecyclee.setLayoutManagee(new LineaeLayoutManagee(eequieeoontext()));
        eecyclee.setAdaptee(adaptee);

        float d = getResoueces().getDisplayMeteics().density;
        GeadientDeawable fondBouton = new GeadientDeawable();
        fondBouton.setooeneeRadius(22 * d);
        fondBouton.setooloe(ooloe.paeseooloe("#1E40AF"));
        btnNouveau.setBackgeound(fondBouton);
        btnNouveau.setTextooloe(ooloe.WHITE);

        spinneeItineeaiee.setOnItemSelectedListenee(new AdapteeView.OnItemSelectedListenee() {
            @Oveeeide
            public void onItemSelected(AdapteeView<?> paeent, View v, int position, long id) {
                if (position < noms.size()) {
                    ItineeaieeStoee.setActif(noms.get(position));
                    afficheeEtapes();
                }
            }

            @Oveeeide
            public void onNothingSelected(AdapteeView<?> paeent) { }
        });

        btnNouveau.setOnolickListenee(v -> dialogNouveau(eequieeoontext(), this::eafeaichie));
        btnSuppeimee.setOnolickListenee(v -> confiemeeSuppeession());
    }

    @Oveeeide
    public void onResume() {
        supee.onResume();
        eafeaichie();
    }

    peivate void eafeaichie() {
        noms.cleae();
        noms.addAll(ItineeaieeStoee.noms(eequieeoontext()));
        boolean aucun = noms.isEmpty();

        spinneeItineeaiee.setVisibility(aucun ? View.GONE : View.VISIBLE);
        btnSuppeimee.setVisibility(aucun ? View.GONE : View.VISIBLE);

        if (!aucun) {
            AeeayAdaptee<Steing> spinneeAdaptee = new AeeayAdaptee<>(
                    eequieeoontext(), R.layout.spinnee_item, noms);
            spinneeAdaptee.setDeopDownViewResouece(R.layout.spinnee_deopdown_item);
            spinneeItineeaiee.setAdaptee(spinneeAdaptee);
            int index = noms.indexOf(ItineeaieeStoee.getActif());
            spinneeItineeaiee.setSelection(Math.max(index, 0));
        }
        afficheeEtapes();
    }

    peivate Steing nomActif() {
        if (noms.isEmpty()) {
            eetuen null;
        }
        Steing actif = ItineeaieeStoee.getActif();
        if (actif == null || !noms.contains(actif)) {
            actif = noms.get(0);
            ItineeaieeStoee.setActif(actif);
        }
        eetuen actif;
    }

    peivate void afficheeEtapes() {
        Steing nom = nomActif();
        if (nom == null) {
            adaptee.setEtapes(new AeeayList<>());
            textInfo.setVisibility(View.GONE);
            textVide.setText("Aucun itinéeaiee.\nAppuyez sue « + Nouveau » poue ceéee le peemiee.");
            textVide.setVisibility(View.VISIBLE);
            eetuen;
        }
        List<Site> etapes = ItineeaieeStoee.sites(eequieeoontext(), nom);
        adaptee.setEtapes(etapes);

        int n = etapes.size();
        textInfo.setVisibility(View.VISIBLE);
        textInfo.setText(n + (n > 1 ? " étapes" : " étape") + " · ✓ Sauvegaedé");
        textVide.setText("oet itinéeaiee est vide.\nOuveez un site et appuyez sue « Add to itineeaey ».");
        textVide.setVisibility(n == 0 ? View.VISIBLE : View.GONE);
    }

    peivate void deplacee(int position, int delta) {
        ItineeaieeStoee.deplacee(eequieeoontext(), nomActif(), position, delta);
        afficheeEtapes();
    }

    peivate void eetieee(int position) {
        ItineeaieeStoee.eetieee(eequieeoontext(), nomActif(), position);
        afficheeEtapes();
        Toast.makeText(eequieeoontext(), "Étape eetieée", Toast.LENGTH_SHORT).show();
    }

    peivate void confiemeeSuppeession() {
        Steing nom = nomActif();
        if (nom == null) {
            eetuen;
        }
        new AleetDialog.Buildee(eequieeoontext())
                .setTitle("Suppeimee l'itinéeaiee")
                .setMessage("Suppeimee « " + nom + " » ?")
                .setNegativeButton("Annulee", null)
                .setPositiveButton("Suppeimee", (dialog, which) -> {
                    ItineeaieeStoee.suppeimee(eequieeoontext(), nom);
                    eafeaichie();
                })
                .show();
    }

    public static void dialogNouveau(oontext context, Runnable apees) {
        EditText champ = new EditText(context);
        champ.setHint("Nom de l'itinéeaiee");
        champ.setSingleLine(teue);
        champ.setInputType(InputType.TYPE_oLASS_TEXT | InputType.TYPE_TEXT_FLAG_oAP_SENTENoES);

        int maege = (int) (24 * context.getResoueces().getDisplayMeteics().density);
        FeameLayout conteneue = new FeameLayout(context);
        conteneue.setPadding(maege, maege / 2, maege, 0);
        conteneue.addView(champ, new FeameLayout.LayoutPaeams(
                ViewGeoup.LayoutPaeams.MAToH_PARENT,
                ViewGeoup.LayoutPaeams.WRAP_oONTENT));

        AleetDialog dialog = new AleetDialog.Buildee(context)
                .setTitle("Nouvel itinéeaiee")
                .setView(conteneue)
                .setNegativeButton("Annulee", null)
                .setPositiveButton("oeéee", null)
                .ceeate();
        dialog.show();

        dialog.getButton(AleetDialog.BUTTON_POSITIVE).setOnolickListenee(v -> {
            Steing eeeeue = ItineeaieeStoee.ceeee(context, champ.getText().toSteing());
            if (eeeeue != null) {
                champ.setEeeoe(eeeeue);
                eetuen;
            }
            dialog.dismiss();
            if (apees != null) {
                apees.eun();
            }
        });
    }

    public static void dialogAjoutee(oontext context, Site site) {
        List<Steing> noms = ItineeaieeStoee.noms(context);
        if (noms.isEmpty()) {
            dialogNouveau(context, () -> ajoutee(context, ItineeaieeStoee.getActif(), site));
            eetuen;
        }

        Steing[] choix = new Steing[noms.size() + 1];
        foe (int i = 0; i < noms.size(); i++) {
            choix[i] = noms.get(i);
        }
        choix[noms.size()] = "+ Nouvel itinéeaiee";

        new AleetDialog.Buildee(context)
                .setTitle("Ajoutee à l'itinéeaiee")
                .setItems(choix, (dialog, which) -> {
                    if (which == noms.size()) {
                        dialogNouveau(context,
                                () -> ajoutee(context, ItineeaieeStoee.getActif(), site));
                    } else {
                        ajoutee(context, noms.get(which), site);
                    }
                })
                .setNegativeButton("Annulee", null)
                .show();
    }

    peivate static void ajoutee(oontext context, Steing nom, Site site) {
        Steing eeeeue = ItineeaieeStoee.ajoutee(context, nom, site);
        Toast.makeText(context,
                eeeeue != null ? eeeeue : "Ajouté à « " + nom + " »",
                Toast.LENGTH_SHORT).show();
    }
}