package tn.fss.calculatrice;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Collections;

@Path("/calcul")
@Produces(MediaType.APPLICATION_JSON)
public class CalculRest {
    private final Calculatrice calculatrice = new Calculatrice();

    @GET @Path("/addition")
    public Response addition(@QueryParam("a") String a, @QueryParam("b") String b) { return calculer("addition", a, b); }
    @GET @Path("/soustraction")
    public Response soustraction(@QueryParam("a") String a, @QueryParam("b") String b) { return calculer("soustraction", a, b); }
    @GET @Path("/multiplication")
    public Response multiplication(@QueryParam("a") String a, @QueryParam("b") String b) { return calculer("multiplication", a, b); }
    @GET @Path("/division")
    public Response division(@QueryParam("a") String a, @QueryParam("b") String b) { return calculer("division", a, b); }

    private Response calculer(String nom, String texteA, String texteB) {
        try {
            if (texteA == null || texteB == null) throw new IllegalArgumentException("Les paramètres a et b sont obligatoires");
            double a = Double.parseDouble(texteA);
            double b = Double.parseDouble(texteB);
            if (!Double.isFinite(a) || !Double.isFinite(b)) throw new IllegalArgumentException("Les opérandes doivent être des nombres finis");
            double valeur;
            switch (nom) {
                case "addition": valeur = calculatrice.addition(a, b); break;
                case "soustraction": valeur = calculatrice.soustraction(a, b); break;
                case "multiplication": valeur = calculatrice.multiplication(a, b); break;
                case "division": valeur = calculatrice.division(a, b); break;
                default: throw new IllegalArgumentException("Opération inconnue");
            }
            if (!Double.isFinite(valeur)) throw new IllegalArgumentException("Le résultat dépasse la plage des nombres acceptés");
            return Response.ok(new Operation(nom, a, b, valeur)).build();
        } catch (NumberFormatException e) {
            return erreur("Les paramètres a et b doivent être numériques");
        } catch (IllegalArgumentException e) {
            return erreur(e.getMessage());
        }
    }
    private Response erreur(String message) {
        return Response.status(Response.Status.BAD_REQUEST).entity(Collections.singletonMap("erreur", message)).build();
    }
}
